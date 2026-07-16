package com.omer.ecommercebackend.service;

import com.omer.ecommercebackend.dto.ProductDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    ProductDTO saveProduct(ProductDTO productDTO);

    List<ProductDTO> getAllProducts();

    ProductDTO getProductById(Long id);

    ProductDTO updateProduct(Long id, ProductDTO productDTO);

    void deleteProduct(Long id);

    // Pagination
    Page<ProductDTO> getProductsWithPagination(int page, int size);

    // Search + Pagination
    Page<ProductDTO> searchProducts(String keyword, int page, int size);

}