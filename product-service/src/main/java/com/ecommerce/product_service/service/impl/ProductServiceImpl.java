package com.ecommerce.product_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductoResponseDTO;
import com.ecommerce.product_service.exception.ResourceNotFoundException;
import com.ecommerce.product_service.mapper.ProductoMapper;
import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepository;
import com.ecommerce.product_service.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductoMapper productoMapper;

    @Override
    public ProductoResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        Product product = productoMapper.toProduct(productRequestDTO);

        Product savedProduct = productRepository.save(product);

        log.info("Product {} guardado", savedProduct.getName());

        return productoMapper.toProductoResponseDTO(savedProduct);
    }

    @Override
    public List<ProductoResponseDTO> getAllProducts() {

        List<Product> products = productRepository.findAll();

        return products.stream().map(t -> productoMapper.toProductoResponseDTO(t)).toList();
    }

    @Override
    public ProductoResponseDTO getProductById(String id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        return productoMapper.toProductoResponseDTO(product);
    }

    @Override
    public ProductoResponseDTO updateProduct(String id, ProductRequestDTO productRequestDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        productoMapper.updateProductFromRequest(productRequestDTO, product);

        Product updateProduct = productRepository.save(product);

        log.info("Product {} actualizado", updateProduct.getName());

        return productoMapper.toProductoResponseDTO(updateProduct);

    }

    @Override
    public void deleteProduct(String id) {

        // Comprueba si ese id existe o no en la BD
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto", "id", id);
        }

        productRepository.deleteById(id);
        log.info("Producto con el id: {} fue eliminado", id);

    }

}
