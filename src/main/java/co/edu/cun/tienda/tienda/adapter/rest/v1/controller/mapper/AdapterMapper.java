package co.edu.cun.tienda.tienda.adapter.rest.v1.controller.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.edu.cun.tienda.tienda.adapter.rest.v1.controller.DTO.AdapterProducts;
import co.edu.cun.tienda.tienda.domain.DTO.ProductsDomain;

@Mapper(componentModel = "spring")
public interface AdapterMapper {

    @Mapping(target = "identificator", source = "id")
    @Mapping(target = "productName", source = "nombre")
    @Mapping(target = "productDescription", source = "descripcion")
    @Mapping(target = "productPrice", source = "precio")
    @Mapping(target = "productImage", source = "imagen")
    @Mapping(target = "productCategory", source = "categoria")
    AdapterProducts toAdapterProducts(ProductsDomain productsDomain);


    @Mapping(target = "id", source = "identificator")
    @Mapping(target = "nombre", source = "productName")
    @Mapping(target = "descripcion", source = "productDescription")
    @Mapping(target = "precio", source = "productPrice")
    @Mapping(target = "imagen", source = "productImage")
    @Mapping(target = "categoria", source = "productCategory")
    ProductsDomain toProductsDomain(AdapterProducts adapterProducts);
    
}
