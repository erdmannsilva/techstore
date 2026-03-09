package br.com.t2_fat.techstore.config;

import br.com.t2_fat.techstore.domain.Category;
import br.com.t2_fat.techstore.domain.Product;
import br.com.t2_fat.techstore.repository.CategoryRepository;
import br.com.t2_fat.techstore.repository.ProductRepository;
import br.com.t2_fat.techstore.services.ProductService;
import br.com.t2_fat.techstore.api.dto.ProductDTO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepo;
    private final ProductRepository productRepo;
    private final ProductService productService;

    public DataLoader(CategoryRepository categoryRepo, ProductRepository productRepo, ProductService productService) {
        this.categoryRepo = categoryRepo;
        this.productRepo = productRepo;
        this.productService = productService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepo.count() == 0) {
            Category eletronicos = new Category();
            eletronicos.setName("Eletrônicos");
            eletronicos.setSlug("eletronicos");
            categoryRepo.save(eletronicos);

            Category perifericos = new Category();
            perifericos.setName("Periféricos");
            perifericos.setSlug("perifericos");
            categoryRepo.save(perifericos);

            Category livros = new Category();
            livros.setName("Livros");
            livros.setSlug("livros");
            categoryRepo.save(livros);

            Category acessorios = new Category();
            acessorios.setName("Acessórios");
            acessorios.setSlug("acessorios");
            categoryRepo.save(acessorios);

            productService.cadastrarProdutoCompleto(new ProductDTO(
                    "Smartphone X",
                    "Celular de última geração",
                    new BigDecimal("2999.99"),
                    eletronicos.getId()));

            productService.cadastrarProdutoCompleto(new ProductDTO(
                    "Mouse Wireless",
                    "Mouse ergonômico sem fio",
                    new BigDecimal("150.00"),
                    perifericos.getId()));

        }
    }
}

