package com.ecommerce.product_service.dataloader;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

//Esta clase sirve para llenar la BD con datos de prueba
@Component
@RequiredArgsConstructor
public class TestDataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    // Este método ese ejecuta automaticamente cuando la aplicacion arranca y se
    // ejecuta una sola vez
    @Override
    public void run(String... args) throws Exception {

        Product product = Product.builder().name("Samsung Galaxy S24").description("Smartphone con IA")
                .price(BigDecimal.valueOf(1200)).build();

        this.productRepository.save(product);

        System.out.println("Datos de prueba cargados: " + product.getName());
    }

}
