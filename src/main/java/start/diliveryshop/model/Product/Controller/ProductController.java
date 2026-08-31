package start.diliveryshop.model.Product.Controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.Product.DTO.ProductCreateDTO;
import start.diliveryshop.model.Product.DTO.ProductResponceDTO;
import start.diliveryshop.model.Product.DTO.ProductUpdateNameDTO;
import start.diliveryshop.model.Product.DTO.ProductUpdatePriceDTO;
import start.diliveryshop.model.Product.Service.ProductService;

import java.util.List;

@RestController
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/product")
    @Operation(summary = "Cоздать продукт", description = "создает продукт с помощью json")
    public ResponseEntity<ProductResponceDTO> createProduct(@Valid @RequestBody ProductCreateDTO productCreateDTO){
        return ResponseEntity.ok(productService.createProduct(productCreateDTO));
    }

    @GetMapping("/product/{id}")
    @Operation(summary = "Поиск продукта по id")
    public ResponseEntity<ProductResponceDTO> findProductById(@PathVariable int id){
        return ResponseEntity.ok(productService.findProductById(id));
    }

    @GetMapping("/products")
    @Operation(summary = "Вывести все продукты")
    public ResponseEntity<List<ProductResponceDTO>> findallproducts(){
        return ResponseEntity.ok(productService.findAllProduct());
    }

    @PutMapping("/product/name/{id}")
    @Operation(summary = "изменить имя продукту")
    public ResponseEntity<ProductResponceDTO> updateNameProduct(@Valid @RequestBody ProductUpdateNameDTO productUpdateNameDTO, @PathVariable int id){
        return ResponseEntity.ok(productService.updateNameProduct(productUpdateNameDTO,id));
    }

    @PutMapping("/product/price/{id}")
    @Operation(summary = "изменить цену продукта")
    public ResponseEntity<ProductResponceDTO> updatePriceProduct(@Valid @RequestBody ProductUpdatePriceDTO productUpdatePriceDTO, @PathVariable int id){
        return ResponseEntity.ok(productService.updatePriceProduct(productUpdatePriceDTO,id));
    }

    @DeleteMapping("/product/{id}")
    @Operation(summary = "удалить по id продукт")
    public void deleteProduct(@Valid @PathVariable int id){
        productService.deleteProduct(id);
    }
}
