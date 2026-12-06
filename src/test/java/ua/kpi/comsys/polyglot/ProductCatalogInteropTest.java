package ua.kpi.comsys.polyglot;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Assertions.*;
import ua.kpi.comsys.polyglot.java.*;
import ua.kpi.comsys.polyglot.kotlin.*;
class ProductCatalogInteropTest {
    @Test void queryRejectsNullAndInvalidIds() {
        assertThrows(NullPointerException.class, () -> new ProductBatchQuery(null, "ALL"));
        assertThrows(IllegalArgumentException.class, () -> new ProductBatchQuery(List.of(-1L), "ALL"));
    }
    @Test void repositoryReturnsNullForUnknownId() {
        assertNull(new JavaProductRepository().findBasePrice(900L));
    }
    @Test void extensionIsCallableFromJava() {
        assertEquals("<< STORE: KPI-COMSYS-MAIN >>", RepositoryExtensionsKt.storeHeader(new JavaProductRepository()));
    }
    @Test @Timeout(5) void facadeUsesDefaultPriceForUnknownId() throws Exception {
        PricingSummary result = ProductCatalogOptimizer.calculateBatchValueAsync(
            new JavaProductRepository(), List.of(1L, 999L)).get(5, TimeUnit.SECONDS);
        assertEquals(2, result.processedCount());
        assertEquals(new BigDecimal("209.99"), result.totalCatalogValue());
        assertEquals(List.of("ALL"), result.categories());
    }
    @Test @Timeout(5) void explicitFallbackIsAccepted() throws Exception {
        PricingSummary result = ProductCatalogOptimizer.calculateBatchValueAsync(
            new JavaProductRepository(), List.of(12345L), new BigDecimal("3.25")).get(5, TimeUnit.SECONDS);
        assertEquals(new BigDecimal("3.25"), result.totalCatalogValue());
    }
}
