package com.ecommerce.product_service.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ecommerce.product_service.model.Product;

//Repositorio para el acceso de datos de tipo Producto
public interface ProductRepository extends MongoRepository<Product, String> {

}
