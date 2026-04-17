package co.edu.cun.tienda.tienda.domain;

import org.springframework.stereotype.Service;

import co.edu.cun.tienda.tienda.application.IProducts;
import co.edu.cun.tienda.tienda.domain.DTO.PersonExternalDomain;
import co.edu.cun.tienda.tienda.domain.DTO.ProductsDomain;
import co.edu.cun.tienda.tienda.infraestrucure.Entity.Products;
import co.edu.cun.tienda.tienda.infraestrucure.Repository.IProductsRespository;
import co.edu.cun.tienda.tienda.infraestrucure.mapper.InfraMapper;
import jakarta.transaction.Transactional;

@Service
public class ProductsImpl implements IProducts {

    private final IProductsRespository repository;
    private final InfraMapper mapper;

    public ProductsImpl(IProductsRespository repository, InfraMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public ProductsDomain createProduct(ProductsDomain productsDomain) {
        Products products = mapper.toProducts(productsDomain);
        products = repository.save(products);
        return mapper.toProductsDomain(products);
    }

    @Override
    public ProductsDomain getProductById(Long id) {
        Products products = repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return mapper.toProductsDomain(products);
    }

    @Override
    @Transactional
    public ProductsDomain updateProduct(ProductsDomain productsDomain, Long id) {
        Products products = mapper.toProducts(this.getProductById(id));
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
    public PersonExternalDomain getPersonById(Long idPerson) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
