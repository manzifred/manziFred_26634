package auca.ac.rw.restfullApiAssignment.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import auca.ac.rw.restfullApiAssignment.modal.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepo; 

    public String saveProduct(Product product){

        Optional<Product> checkProduct = productRepo.findById(product.getId());
        
        if(checkProduct.isPresent()){
            return "Product with id "+ product.getId() + " already exists.";
        }else{
                 productRepo.save(product);
                 return "Product saved successfully.";
        }
       

    }

    public Product create(Product product){
        return productRepo.save(product);
    }

    public List<Product> findAll(){
        return productRepo.findAll();
    }

    public Optional<Product> findById(Long id){
        return productRepo.findById(id);
    }

    public Optional<Product> update(Long id, Product data){
        Optional<Product> existing = productRepo.findById(id);
        if(existing.isEmpty()){
            return Optional.empty();
        }
        Product p = existing.get();
        p.setName(data.getName());
        p.setDescription(data.getDescription());
        p.setPrice(data.getPrice());
        p.setCategory(data.getCategory());
        p.setStockQuantity(data.getStockQuantity());
        Product saved = productRepo.save(p);
        return Optional.of(saved);
    }

    public boolean delete(Long id){
        Optional<Product> existing = productRepo.findById(id);
        if(existing.isEmpty()){
            return false;
        }
        productRepo.deleteById(id);
        return true;
    }
}
