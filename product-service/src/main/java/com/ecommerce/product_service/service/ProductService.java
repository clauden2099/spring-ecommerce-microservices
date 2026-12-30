package com.ecommerce.product_service.service;

import java.util.List;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductoResponseDTO;

public interface ProductService {

    ProductoResponseDTO createProduct(ProductRequestDTO productRequestDTO);

    List<ProductoResponseDTO> getAllProducts();

    ProductoResponseDTO getProductById(String id);

    ProductoResponseDTO updateProduct(String id, ProductRequestDTO productRequestDTO);

    void deleteProduct(String id);

}
