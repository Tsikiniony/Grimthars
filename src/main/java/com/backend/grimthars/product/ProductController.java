package com.backend.grimthars.product;

import com.backend.grimthars.common.ApiResponse;
import com.backend.grimthars.product.dto.PagedResponse;
import com.backend.grimthars.product.dto.ProductRequest;
import com.backend.grimthars.product.dto.ProductResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(@RequestBody @Valid ProductRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Produit créé", productService.create(request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<ProductResponse>>> getProducts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        PagedResponse<ProductResponse> result = productService.getProducts(
                search, category, minPrice, maxPrice, page, size, sortBy, sortDir
        );
        return ResponseEntity.ok(ApiResponse.ok("Produits récupérés", result));
    }
}
