package com.springcart.ecommerce.controller;

import com.springcart.ecommerce.dto.CatalogDtos;
import com.springcart.ecommerce.entity.Category;
import com.springcart.ecommerce.entity.Product;
import com.springcart.ecommerce.service.CatalogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CatalogController {
    private final CatalogService catalogService;

    @PostMapping("/categories")
    @PreAuthorize("hasRole('ADMIN')")
    public Category createCategory(@Valid @RequestBody CatalogDtos.CategoryRequest request) {
        return catalogService.createCategory(request);
    }

    @PutMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Category updateCategory(@PathVariable Long id, @Valid @RequestBody CatalogDtos.CategoryRequest request) {
        return catalogService.updateCategory(id, request);
    }

    @DeleteMapping("/categories/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCategory(@PathVariable Long id) {
        catalogService.deleteCategory(id);
    }

    @PostMapping("/products")
    @PreAuthorize("hasRole('ADMIN')")
    public Product createProduct(@Valid @RequestBody CatalogDtos.ProductRequest request) {
        return catalogService.createProduct(request);
    }

    @PutMapping("/products/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Product updateProduct(@PathVariable Long id, @Valid @RequestBody CatalogDtos.ProductRequest request) {
        return catalogService.updateProduct(id, request);
    }

    @DeleteMapping("/products/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteProduct(@PathVariable Long id) {
        catalogService.deleteProduct(id);
    }

    @GetMapping("/products")
    public Page<Product> listProducts(@RequestParam(required = false) Long categoryId,
                                      @RequestParam(required = false) String keyword,
                                      Pageable pageable) {
        return catalogService.listProducts(categoryId, keyword, pageable);
    }
}
