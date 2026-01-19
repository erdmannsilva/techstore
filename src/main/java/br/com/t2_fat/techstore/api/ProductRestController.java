package br.com.t2_fat.techstore.api;
import br.com.t2_fat.techstore.domain.Product;
import br.com.t2_fat.techstore.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.t2_fat.techstore.api.dto.ProductDTO;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {

    private final ProductService service;

    public ProductRestController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.cadastrarProdutoCompleto(dto));
    }
}