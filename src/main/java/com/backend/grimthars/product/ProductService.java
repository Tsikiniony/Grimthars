package com.backend.grimthars.product;

import com.backend.grimthars.product.dto.PagedResponse;
import com.backend.grimthars.product.dto.ProductRequest;
import com.backend.grimthars.product.dto.ProductResponse;
import com.backend.grimthars.product.entity.Product;
import com.backend.grimthars.product.repository.ProductRepository;
import com.backend.grimthars.product.repository.ProductSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        product.setStock(request.getStock());
        return ProductResponse.from(productRepository.save(product));
    }

    public PagedResponse<ProductResponse> getProducts(String search, String category,
            Double minPrice, Double maxPrice, int page, int size, String sortBy, String sortDir) {
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        if (search != null && !search.isBlank()) {
            spec = spec.and(ProductSpec.searchByKeyword(search));
        }
        if (category != null && !category.isBlank()) {
            spec = spec.and(ProductSpec.hasCategory(category));
        }
        if (minPrice != null && maxPrice != null) {
            spec = spec.and(ProductSpec.priceBetween(minPrice, maxPrice));
        } else if (minPrice != null) {
            spec = spec.and(ProductSpec.priceMin(minPrice));
        } else if (maxPrice != null) {
            spec = spec.and(ProductSpec.priceMax(maxPrice));
        }

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        var pageable = PageRequest.of(page, size, sort);

        return PagedResponse.from(
                productRepository.findAll(spec, pageable).map(ProductResponse::from)
        );
    }
}
