package com.ecommerce.product_service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.ecommerce.product_service.dto.ProductRequestDTO;
import com.ecommerce.product_service.dto.ProductoResponseDTO;
import com.ecommerce.product_service.model.Product;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mapping(target = "id", ignore = true)
    Product toProduct(ProductRequestDTO productRequestDTO);

    ProductoResponseDTO toProductoResponseDTO(Product product);

    // Aquí se estan copiando los datos de la request al producto
    @Mapping(target = "id", ignore = true)
    void updateProductFromRequest(ProductRequestDTO productRequestDTO, @MappingTarget Product product);

}
