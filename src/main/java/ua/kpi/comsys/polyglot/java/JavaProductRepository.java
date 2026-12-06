package ua.kpi.comsys.polyglot.java;
import org.jspecify.annotations.Nullable;
import java.math.BigDecimal;
import java.util.Map;
public class JavaProductRepository {
    private final Map<Long, BigDecimal> knownPrices = Map.of(
        1L, new BigDecimal("199.99"),
        2L, new BigDecimal("75.50"),
        3L, new BigDecimal("449.00"),
        4L, new BigDecimal("899.99"),
        5L, new BigDecimal("25.00")
    );
    /** Simulates blocking I/O, 150–250 ms per lookup. May return null for unknown products. */
    public @Nullable BigDecimal findBasePrice(long productId) {
        if (productId <= 0) throw new IllegalArgumentException("productId must be positive");
        try { Thread.sleep(java.util.concurrent.ThreadLocalRandom.current().nextInt(150, 251)); }
        catch (InterruptedException ex) { Thread.currentThread().interrupt(); throw new IllegalStateException("Interrupted", ex); }
        return knownPrices.get(productId);
    }
    public String getStoreLocation() { return "KPI-COMSYS-MAIN"; }
}
