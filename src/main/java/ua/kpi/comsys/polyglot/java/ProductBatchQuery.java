package ua.kpi.comsys.polyglot.java;
import java.util.List;
import java.util.Objects;
public record ProductBatchQuery(List<Long> productIds, String categoryFilter) {
    public ProductBatchQuery {
        Objects.requireNonNull(productIds, "Product IDs list required");
        Objects.requireNonNull(categoryFilter, "Category filter required");
        if (categoryFilter.isBlank()) throw new IllegalArgumentException("categoryFilter cannot be blank");
        if (productIds.stream().anyMatch(id -> id == null || id <= 0))
            throw new IllegalArgumentException("product IDs must be positive and non-null");
        productIds = List.copyOf(productIds);
    }
}
