package br.com.t2_fat.techstore.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import br.com.t2_fat.techstore.domain.Category;
import br.com.t2_fat.techstore.domain.Product;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ProductRepository productRepository;

    @Test
    @DisplayName("Deve salvar e buscar um produto pelo ID")
    void deveSalvarEBuscarProdutoPeloId() {
        // Arrange
        Category category = new Category();
        category.setName("Livros");
        entityManager.persist(category);

        Product product = new Product();
        product.setName("Clean Code");
        product.setDescription("Livro sobre código limpo");
        product.setPrice(new BigDecimal("90.00"));
        product.setCategory(category);

        entityManager.persist(product);
        entityManager.flush();

        // Act
        Optional<Product> foundProduct = productRepository.findById(product.getId());

        // Assert
        assertTrue(foundProduct.isPresent());
        assertEquals("Clean Code", foundProduct.get().getName());
        assertEquals(new BigDecimal("90.00"), foundProduct.get().getPrice());
    }

    @Test
    @DisplayName("Deve retornar vazio ao buscar ID inexistente")
    void deveRetornarVazioAoBuscarIdInexistente() {
        Optional<Product> foundProduct = productRepository.findById(999L);
        assertTrue(foundProduct.isEmpty());
    }

    @Test
    @DisplayName("Deve deletar um produto")
    void deveDeletarProduto() {
        // Arrange
        Category category = new Category();
        category.setName("Filmes");
        entityManager.persist(category);

        Product product = new Product();
        product.setName("Matrix");
        product.setDescription("Filme Matrix");
        product.setPrice(new BigDecimal("30.00"));
        product.setCategory(category);

        entityManager.persist(product);
        entityManager.flush();

        // Act
        productRepository.deleteById(product.getId());

        // Assert
        Optional<Product> foundProduct = productRepository.findById(product.getId());
        assertTrue(foundProduct.isEmpty());
    }

    @Test
    @DisplayName("Deve buscar produto pelo nome")
    void deveBuscarProdutoPeloNome() {
        // Arrange
        Category category = new Category();
        category.setName("Jogos");
        entityManager.persist(category);

        Product product = new Product();
        product.setName("Fifa");
        product.setDescription("Jogo de futebol");
        product.setPrice(new BigDecimal("300.00"));
        product.setCategory(category);

        entityManager.persist(product);
        entityManager.flush();

        // Act
        Optional<Product> foundProduct = productRepository.findByName("Fifa");

        // Assert
        assertTrue(foundProduct.isPresent());
        assertEquals("Fifa", foundProduct.get().getName());
    }
}
