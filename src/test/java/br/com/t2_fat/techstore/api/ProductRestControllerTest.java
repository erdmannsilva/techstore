package br.com.t2_fat.techstore.api;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.t2_fat.techstore.api.dto.ProductDTO;
import br.com.t2_fat.techstore.domain.Product;
import br.com.t2_fat.techstore.services.ProductService;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

@WebMvcTest(ProductRestController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProductRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Deve cadastrar um produto com sucesso e retornar 201 Created")
    void deveCadastrarProdutoComSucesso() throws Exception {
        // Cenário (Arrange)
        ProductDTO dto = new ProductDTO("Notebook", "Notebook Dell", new BigDecimal("3500.00"), 1L);

        Product productSalvo = new Product();
        productSalvo.setId(1L);
        productSalvo.setName("Notebook");
        productSalvo.setDescription("Notebook Dell");
        productSalvo.setPrice(new BigDecimal("3500.00"));

        when(productService.cadastrarProdutoCompleto(any(ProductDTO.class))).thenReturn(productSalvo);

        // Ação (Act) e Verificação (Assert)
        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Notebook"))
                .andExpect(jsonPath("$.price").value(3500.00));
    }

    @Test
    @DisplayName("Deve buscar produto por ID com sucesso")
    void deveBuscarProdutoPorIdComSucesso() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setName("Monitor");
        product.setPrice(new BigDecimal("500.00"));

        when(productService.findById(1L)).thenReturn(product);

        mockMvc.perform(get("/api/products/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Monitor"));
    }

    @Test
    @DisplayName("Deve listar produtos com sucesso")
    void deveListarProdutos() throws Exception {
        Product p1 = new Product();
        p1.setId(1L);
        p1.setName("Mouse");

        Product p2 = new Product();
        p2.setId(2L);
        p2.setName("Teclado");

        when(productService.findAll()).thenReturn(java.util.List.of(p1, p2));

        mockMvc.perform(get("/api/products")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Mouse"))
                .andExpect(jsonPath("$[1].name").value("Teclado"));
    }

    @Test
    @DisplayName("Deve deletar produto com sucesso")
    void deveDeletarProduto() throws Exception {
        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());
    }
}
