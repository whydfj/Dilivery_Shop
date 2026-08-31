package start.diliveryshop.model.StorageProduct.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.Storage.Service.StorageService;
import start.diliveryshop.model.StorageProduct.DTO.*;
import start.diliveryshop.model.StorageProduct.Repository.StorageProductRepository;
import start.diliveryshop.model.StorageProduct.Service.StorageProductService;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.util.List;

@Tag(name = "Подсчет количества продуктов на складе")
@RestController
public class StorageProductController {

    private StorageProductService storageProductService;

    public StorageProductController(StorageProductService storageProductService) {
        this.storageProductService = storageProductService;
    }

    @PostMapping("StorageProduct/")
    @Operation(summary = "Добавляет продукты в склад")
    public ResponseEntity<StorageProductResponceDTO> createStorageProduct(@Valid @RequestBody StorageProductCreateDTO dto){
        return ResponseEntity.ok(storageProductService.createStorageProduct(dto));
    }

    @GetMapping("StorageProducts/")
    @Operation(summary = "Выводит весь список продуктов на складах")
    public ResponseEntity<List<StorageProductResponceDTO>> findAll(){
        return ResponseEntity.ok(storageProductService.findAll());
    }

    @GetMapping("StorageProduct/{id}")
    @Operation(summary = "Выводит из таблицы id добавления")
    public ResponseEntity<StorageProductResponceDTO> findById(@PathVariable int id){
        return ResponseEntity.ok(storageProductService.findById(id));
    }

    @DeleteMapping("StorageProduct/{id}")
    @Operation(summary = "удаляет из таблицы id добавления")
    public void deleteById(@PathVariable int id){
        storageProductService.deleteStorageProduct(id);
    }

    @PostMapping("/search/by-product")
    @Operation(summary = "Найти на каких складах лежит конкретный продукт", description = "Передавать product_id в RequestBody")
    public ResponseEntity<List<StorageProductResponceDTO>> findByidProduct(@Valid @RequestBody StorageProductFindAndUpdateByProduct dto) {
        return ResponseEntity.ok(storageProductService.findByidProduct(dto));
    }

    @PostMapping("/search/by-storage")
    @Operation(summary = "Посмотреть все товары на конкретном складе", description = "Передавать storage_id в RequestBody")
    public ResponseEntity<List<StorageProductResponceDTO>> findByIdStorage(@Valid @RequestBody StorageProductFindAndUpdateByStorage dto) {
        return ResponseEntity.ok(storageProductService.findByIdStorage(dto));
    }

    @PostMapping("/search/exact")
    @Operation(summary = "Найти точное количество конкретного товара на конкретном складе")
    public ResponseEntity<StorageProductResponceDTO> findByIdProductAndStorage(@Valid @RequestBody StorageProductFindByIdStorageAndProduct dto) {
        return ResponseEntity.ok(storageProductService.findByIdProductAndStorage(dto));
    }

    @PutMapping("/{id}/move-to-storage")
    @Operation(summary = "Переместить товар на другой склад", description = "Изменяет привязку склада у существующей записи хранения")
    public ResponseEntity<StorageProductResponceDTO> updateByIdStorage(@Valid @RequestBody StorageProductFindAndUpdateByStorage dto, @PathVariable int id) {
        return ResponseEntity.ok(storageProductService.updateByIdStorage(dto, id));
    }

    @PutMapping("/{id}/change-product")
    @Operation(summary = "Заменить продукт в записи хранения")
    public ResponseEntity<StorageProductResponceDTO> updateByIdProduct(@Valid @RequestBody StorageProductFindAndUpdateByProduct dto, @PathVariable int id) {
        return ResponseEntity.ok(storageProductService.updateByIdProduct(dto, id));
    }

    @PutMapping("/change-value")
    @Operation(summary = "Жестко перезаписать (установить) новое количество товара на складе")
    public ResponseEntity<StorageProductResponceDTO> changeValueByIdProductAndStorage(@Valid @RequestBody StorageProductUpdateValue dto) {
        return ResponseEntity.ok(storageProductService.changeValueByIdProductAndStorage(dto));
    }

    @PutMapping("/subtract-value")
    @Operation(summary = "Списать (уменьшить) количество товара на складе", description = "Проверяет остатки. Бросит 400 ошибку, если товара не хватает.")
    public ResponseEntity<StorageProductResponceDTO> updateSubtractValueByIdProductAndStorage(@Valid @RequestBody StorageProductUpdateValue dto) {
        return ResponseEntity.ok(storageProductService.updateSubtractValueByIdProductAndStorage(dto));
    }

    @PutMapping("/add-value")
    @Operation(summary = "Пополнить (увеличить) количество товара на складе")
    public ResponseEntity<StorageProductResponceDTO> updateAddValueByIdProductAndStorage(@Valid @RequestBody StorageProductUpdateValue dto) {
        return ResponseEntity.ok(storageProductService.updateAddValueByIdProductAndStorage(dto));
    }

}
