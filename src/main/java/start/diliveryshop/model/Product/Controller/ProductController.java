package start.diliveryshop.model.Product.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.Product.DTO.*;
import start.diliveryshop.model.Product.Service.ProductService;

import java.util.List;

@Tag(name = "Продукт, и его информация")
@RestController
public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/product")
    @Operation(summary = "Cоздать продукт", description = "создает продукт с помощью json")
    public ResponseEntity<ProductResponceDTO> createProduct(@Valid @RequestBody ProductCreateDTO dto){
        return ResponseEntity.ok(productService.createProduct(dto));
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
    public ResponseEntity<ProductResponceDTO> updateNameProduct(@Valid @RequestBody ProductUpdateNameDTO dto, @PathVariable int id){
        return ResponseEntity.ok(productService.updateNameProduct(dto,id));
    }

    @PutMapping("/product/price/{id}")
    @Operation(summary = "изменить цену продукта")
    public ResponseEntity<ProductResponceDTO> updatePriceProduct(@Valid @RequestBody ProductUpdatePriceDTO dto, @PathVariable int id){
        return ResponseEntity.ok(productService.updatePriceProduct(dto,id));
    }

    @PutMapping("/product/price_cost/{id}")
    @Operation(summary = "изменить закупочную цену продукта")
    public ResponseEntity<ProductResponceDTO> updatePriceCostProduct(@Valid @RequestBody ProductUpdatePriceCostDTO dto, @PathVariable int id){
        return ResponseEntity.ok(productService.updatePriceCostProduct(dto,id));
    }

    @DeleteMapping("/product/{id}")
    @Operation(summary = "удалить по id продукт")
    public void deleteProduct(@Valid @PathVariable int id){
        productService.deleteProduct(id);
    }
}
