package br.com.t2_fat.techstore.services;

import java.util.List;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.t2_fat.techstore.api.dto.ProductDTO;
import br.com.t2_fat.techstore.domain.Category;
import br.com.t2_fat.techstore.domain.PriceHistory;
import br.com.t2_fat.techstore.domain.Product;
import br.com.t2_fat.techstore.repository.CategoryRepository;
import br.com.t2_fat.techstore.repository.PriceHistoryRepository;
import br.com.t2_fat.techstore.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final PriceHistoryRepository priceRepo;

    public ProductService(
            ProductRepository productRepo,
            CategoryRepository categoryRepo,
            PriceHistoryRepository priceRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
        this.priceRepo = priceRepo;
    }

    @Transactional
    public Product cadastrarProdutoCompleto(ProductDTO dto) {

        Category category = categoryRepo.findById(dto.categoryId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Categoria não encontrada"));

        Product product = new Product();
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setCategory(category);
        product.setPrice(dto.price());

        product = productRepo.save(product);

        PriceHistory price = new PriceHistory();
        price.setProduct(product);
        price.setPrice(dto.price());
        price.setEffectiveDate(LocalDate.now());

        priceRepo.save(price);

        return product;
    }

    public List<Product> findAll() {
        return productRepo.findAll();
    }

    public Product findById(Long id) {
        return productRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));
    }

    @Transactional
    public Product update(Long id, ProductDTO dto) {
        Product product = findById(id);
        
        Category category = categoryRepo.findById(dto.categoryId())
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));

        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setCategory(category);

        return productRepo.save(product);
    }

    public void delete(Long id) {
        Product product = findById(id);
        productRepo.delete(product);
    }
}
