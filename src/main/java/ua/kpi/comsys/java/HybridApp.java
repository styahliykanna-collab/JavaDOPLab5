package ua.kpi.comsys.java;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import ua.kpi.comsys.polyglot.java.*;
import ua.kpi.comsys.polyglot.kotlin.*;

public final class HybridApp {
    private HybridApp() {}
    public static void main(String[] args) {
        System.out.println("=== Java 25 - Kotlin Polyglot Interop Application ===");
        JavaProductRepository repo = new JavaProductRepository();
        // Kotlin top-level extension is callable as a static Java method.
        String badge = RepositoryExtensionsKt.storeHeader(repo);
        System.out.println("Extension Result: " + badge);
        // @JvmStatic + @JvmOverloads: no Companion and no explicit fallback argument.
        CompletableFuture<PricingSummary> future = ProductCatalogOptimizer.calculateBatchValueAsync(
                repo, List.of(1L, 2L, 999L, 3L));
        PricingSummary result = future.join();
        System.out.println("Processed result: " + result);
    }
}
