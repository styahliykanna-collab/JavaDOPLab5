package ua.kpi.comsys.polyglot.kotlin

import java.math.BigDecimal
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executors
import kotlinx.coroutines.*
import kotlinx.coroutines.future.future
import ua.kpi.comsys.polyglot.java.JavaProductRepository
import ua.kpi.comsys.polyglot.java.PricingSummary
import ua.kpi.comsys.polyglot.java.ProductBatchQuery

/** Coroutine service backed by Java 25 virtual threads and exposed to Java using a future facade. */
class ProductCatalogOptimizer(private val repository: JavaProductRepository) : AutoCloseable {
    private val loomExecutor = Executors.newVirtualThreadPerTaskExecutor()
    private val loomDispatcher = loomExecutor.asCoroutineDispatcher()
    private val serviceScope = CoroutineScope(SupervisorJob() + loomDispatcher)

    suspend fun calculateBatchValue(query: ProductBatchQuery, defaultPrice: BigDecimal): PricingSummary = coroutineScope {
        require(defaultPrice >= BigDecimal.ZERO) { "defaultPrice must be >= 0" }
        val prices = query.productIds().map { id ->
            async(loomDispatcher) {
                // Java repository is @NullMarked, but findBasePrice explicitly returns @Nullable.
                repository.findBasePrice(id) ?: defaultPrice
            }
        }.awaitAll()
        val sum = prices.fold(BigDecimal.ZERO, BigDecimal::add)
        PricingSummary(prices.size, sum, listOf(query.categoryFilter()))
    }

    companion object {
        /** Java may call this without Companion and omit defaultPrice. */
        @JvmStatic
        @JvmOverloads
        @Throws(IllegalArgumentException::class)
        fun calculateBatchValueAsync(
            repository: JavaProductRepository,
            productIds: List<Long>,
            defaultPrice: BigDecimal = BigDecimal.TEN
        ): CompletableFuture<PricingSummary> {
            // The instance owns its dispatcher, and must close it once the request finishes.
            val optimizer = ProductCatalogOptimizer(repository)
            val query = ProductBatchQuery(productIds, "ALL")
            return optimizer.serviceScope.future {
                optimizer.calculateBatchValue(query, defaultPrice)
            }.whenComplete { _, _ -> optimizer.close() }
        }
    }

    override fun close() {
        serviceScope.cancel()
        loomDispatcher.close()
    }
}
