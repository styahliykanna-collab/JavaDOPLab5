package ua.kpi.comsys.polyglot.java;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
public record PricingSummary(int processedCount, BigDecimal totalCatalogValue, List<String> categories) {
    public PricingSummary {
        if (processedCount < 0) throw new IllegalArgumentException("processedCount");
        Objects.requireNonNull(totalCatalogValue, "totalCatalogValue");
        categories = List.copyOf(Objects.requireNonNull(categories, "categories"));
    }
}
