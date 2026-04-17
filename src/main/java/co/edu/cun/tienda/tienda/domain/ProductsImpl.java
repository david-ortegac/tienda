package co.edu.cun.tienda.tienda.domain;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import co.edu.cun.tienda.tienda.application.IProducts;
import co.edu.cun.tienda.tienda.domain.DTO.PersonExternalDomain;
import co.edu.cun.tienda.tienda.domain.DTO.ProductsDomain;
import co.edu.cun.tienda.tienda.domain.exception.ExternalServiceException;
import co.edu.cun.tienda.tienda.infraestrucure.Entity.Products;
import co.edu.cun.tienda.tienda.infraestrucure.Repository.IProductsRespository;
import co.edu.cun.tienda.tienda.infraestrucure.mapper.InfraMapper;
import jakarta.transaction.Transactional;

@Service
public class ProductsImpl implements IProducts {

    private final IProductsRespository repository;
    private final InfraMapper mapper;
    private final RestClient rest;

    public ProductsImpl(IProductsRespository repository, InfraMapper mapper, RestClient rest) {
        this.repository = repository;
        this.mapper = mapper;
        this.rest = rest;
    }

    @Override
    @Transactional
    public ProductsDomain createProduct(ProductsDomain productsDomain) {
        Products products = mapper.toProducts(productsDomain);
        products = repository.save(products);
        return mapper.toProductsDomain(products);
    }

    @Override
    public ProductsDomain getProductById(Long id, Long personId) {
        PersonExternalDomain person = this.getPersonById(personId);
        Products products = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

        ProductsDomain productsDomain = mapper.toProductsDomain(products);
        productsDomain.setPerson(person);
        return productsDomain;

    }

    @Override
    @Transactional
    public ProductsDomain updateProduct(ProductsDomain productsDomain, Long id, Long personId) {
        Products products = mapper.toProducts(this.getProductById(id, personId));
        products.setName(productsDomain.getNombre());
        products.setDescription(productsDomain.getDescripcion());
        products.setPrice(productsDomain.getPrecio());
        products.setImage(productsDomain.getImagen());
        products.setCategory(productsDomain.getCategoria());
        products = repository.save(products);
        return mapper.toProductsDomain(products);
    }

    @Override
    @Transactional
    public String deleteProduct(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Product deleted successfully";
        }
        return "Product not deleted successfully";
    }

    @Override
    public PersonExternalDomain getPersonById(Long id) {
        return rest.get()
                .uri("/persons/{id}", id)
                .header("Content-Type", "application/json")
                .retrieve()
                .onStatus(s -> s.value() == 404, (request, response) -> {
                    throw new ExternalServiceException("Person with id " + id + " not found", response.getStatusCode());
                })
                .onStatus(s -> s.is4xxClientError(), (request, response) -> {
                    throw new ExternalServiceException("Client error calling persons service: " + response.getStatusCode().value(), response.getStatusCode());
                })
                .onStatus(s -> s.is5xxServerError(), (request, response) -> {
                    throw new ExternalServiceException("Persons service is unavailable (status " + response.getStatusCode().value() + "). Please try again later.", response.getStatusCode());
                })
                .body(PersonExternalDomain.class);
    }

}
