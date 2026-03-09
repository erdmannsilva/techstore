package br.com.t2_fat.techstore.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.t2_fat.techstore.api.dto.ProductDTO;
import br.com.t2_fat.techstore.domain.Category;
import br.com.t2_fat.techstore.domain.PriceHistory;
import br.com.t2_fat.techstore.domain.Product;
import br.com.t2_fat.techstore.repository.CategoryRepository;
import br.com.t2_fat.techstore.repository.PriceHistoryRepository;
import br.com.t2_fat.techstore.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @InjectMocks
    private ProductService productService;

    @Mock
    private ProductRepository productRepo;

    @Mock
    private CategoryRepository categoryRepo;

    @Mock
    private PriceHistoryRepository priceRepo;

    @Test
    @DisplayName("Deve cadastrar produto completo com sucesso")
    void deveCadastrarProdutoCompletoComSucesso() {
        // Arrange
        ProductDTO dto = new ProductDTO("Smartphone", "Samsung Galaxy", new BigDecimal("2000.00"), 1L);
        Category category = new Category();
        category.setId(1L);
        category.setName("Eletrônicos");

        Product productSalvo = new Product();
        productSalvo.setId(1L);
        productSalvo.setName("Smartphone");
        productSalvo.setDescription("Samsung Galaxy");
        productSalvo.setCategory(category);
        productSalvo.setPrice(new BigDecimal("2000.00"));

        when(categoryRepo.findById(1L)).thenReturn(Optional.of(category));
        when(productRepo.save(any(Product.class))).thenReturn(productSalvo);

        // Act
        Product result = productService.cadastrarProdutoCompleto(dto);

        // Assert
        assertNotNull(result);
        assertEquals("Smartphone", result.getName());
        assertEquals("Eletrônicos", result.getCategory().getName());

        verify(priceRepo).save(any(PriceHistory.class));
    }

    @Test
    @DisplayName("Deve lançar exceção quando a categoria não for encontrada")
    void deveLancarExcecaoQuandoCategoriaNaoEncontrada() {
        // Arrange
        ProductDTO dto = new ProductDTO("Smartphone", "Samsung Galaxy", new BigDecimal("2000.00"), 99L);
        when(categoryRepo.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class, () -> {
            productService.cadastrarProdutoCompleto(dto);
        });

        assertEquals("Categoria não encontrada", exception.getMessage());
    }
    @Test
    @DisplayName("Deve retornar produto por ID")
    void deveRetornarProdutoPorId() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Tablet");
        
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        
        Product result = productService.findById(1L);
        
        assertNotNull(result);
        assertEquals("Tablet", result.getName());
    }

    @Test
    @DisplayName("Deve lançar exceção quando produto não encontrado por ID")
    void deveLancarExcecaoQuandoProdutoNaoEncontradoPorId() {
        when(productRepo.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(EntityNotFoundException.class, () -> productService.findById(1L));
    }

    @Test
    @DisplayName("Deve listar todos os produtos")
    void deveListarTodosOsProdutos() {
        Product p1 = new Product(); p1.setId(1L);
        Product p2 = new Product(); p2.setId(2L);
        
        when(productRepo.findAll()).thenReturn(java.util.List.of(p1, p2));
        
        java.util.List<Product> result = productService.findAll();
        
        assertEquals(2, result.size());
    }

    @Test
    @DisplayName("Deve atualizar produto")
    void deveAtualizarProduto() {
        // Arrange
        Long id = 1L;
        ProductDTO dto = new ProductDTO("Novo Nome", "Nova Desc", new BigDecimal("100.00"), 2L);
        
        Product existingProduct = new Product();
        existingProduct.setId(id);
        existingProduct.setName("Antigo");
        
        Category category = new Category();
        category.setId(2L);
        
        when(productRepo.findById(id)).thenReturn(Optional.of(existingProduct));
        when(categoryRepo.findById(2L)).thenReturn(Optional.of(category));
        when(productRepo.save(any(Product.class))).thenAnswer(i -> i.getArgument(0));
        
        // Act
        Product updated = productService.update(id, dto);
        
        // Assert
        assertEquals("Novo Nome", updated.getName());
        assertEquals("Nova Desc", updated.getDescription());
        assertEquals(new BigDecimal("100.00"), updated.getPrice());
        assertEquals(category, updated.getCategory());
    }

    @Test
    @DisplayName("Deve deletar produto")
    void deveDeletarProduto() {
        Product product = new Product();
        product.setId(1L);
        
        when(productRepo.findById(1L)).thenReturn(Optional.of(product));
        
        productService.delete(1L);
        
        verify(productRepo).delete(product);
    }
}
