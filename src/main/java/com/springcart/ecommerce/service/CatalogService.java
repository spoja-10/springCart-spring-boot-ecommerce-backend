package com.springcart.ecommerce.service;

import com.springcart.ecommerce.dto.CatalogDtos;
import com.springcart.ecommerce.entity.Category;
import com.springcart.ecommerce.entity.Product;
import com.springcart.ecommerce.exception.NotFoundException;
import com.springcart.ecommerce.repository.CategoryRepository;
import com.springcart.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CatalogService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public Category createCategory(CatalogDtos.CategoryRequest req) {
        return categoryRepository.save(Category.builder().name(req.name()).description(req.description()).build());
    }

    public Category updateCategory(Long id, CatalogDtos.CategoryRequest req) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
        category.setName(req.name());
        category.setDescription(req.description());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    @CacheEvict(value = "products", allEntries = true)
    public Product createProduct(CatalogDtos.ProductRequest req) {
        Category category = categoryRepository.findById(req.categoryId()).orElseThrow(() -> new NotFoundException("Category not found"));
        return productRepository.save(Product.builder()
                .name(req.name())
                .description(req.description())
                .price(req.price())
                .inventoryQuantity(req.inventoryQuantity())
                .category(category)
                .build());
    }

    @CacheEvict(value = "products", allEntries = true)
    public Product updateProduct(Long id, CatalogDtos.ProductRequest req) {
        Product product = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        Category category = categoryRepository.findById(req.categoryId()).orElseThrow(() -> new NotFoundException("Category not found"));
        product.setName(req.name());
        product.setDescription(req.description());
        product.setPrice(req.price());
        product.setInventoryQuantity(req.inventoryQuantity());
        product.setCategory(category);
        return productRepository.save(product);
    }

    @CacheEvict(value = "products", allEntries = true)
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Cacheable("products")
    public Page<Product> listProducts(Long categoryId, String keyword, Pageable pageable) {
        if (categoryId != null) {
            return productRepository.findByCategoryId(categoryId, pageable);
        }
        if (keyword != null && !keyword.isBlank()) {
            return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
        }
        return productRepository.findAll(pageable);
    }
}
