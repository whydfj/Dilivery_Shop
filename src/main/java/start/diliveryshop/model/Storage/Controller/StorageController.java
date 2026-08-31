package start.diliveryshop.model.Storage.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.Storage.DTO.StorageCreateDTO;
import start.diliveryshop.model.Storage.DTO.StorageResponceDTO;
import start.diliveryshop.model.Storage.DTO.StorageUpdateNameDTO;
import start.diliveryshop.model.Storage.Service.StorageService;

import java.util.List;

@Tag(name = "Информация о складах")
@RestController
public class StorageController {
    StorageService storageService;

    public StorageController(StorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/storage")
    @Operation(summary = "Cоздать склад", description = "создает склад с помощью json")
    public ResponseEntity<StorageResponceDTO> createStorage(@Valid @RequestBody StorageCreateDTO dto){
        return ResponseEntity.ok(storageService.createStorage(dto));
    }

    @GetMapping("/storage/{id}")
    @Operation(summary = "найти склад по id")
    public ResponseEntity<StorageResponceDTO> findStoragebyid(@PathVariable int id){
        return ResponseEntity.ok(storageService.findStorageById(id));
    }

    @GetMapping("/storages")
    @Operation(summary = "найти все склады")
    public ResponseEntity<List<StorageResponceDTO>> findStoragebyid(){
        return ResponseEntity.ok(storageService.findallStorage());
    }

    @PutMapping("/storage/{id}")
    @Operation(summary = "изменить имя складу по id и json")
    public ResponseEntity<StorageResponceDTO> updateNameStorage(@PathVariable int id,@Valid @RequestBody StorageUpdateNameDTO dto){
        return ResponseEntity.ok(storageService.updateStorageName(dto,id));
    }

    @DeleteMapping("/storage/{id}")
    @Operation(summary = "удалить склад по id")
    public void deleteStorageById(@PathVariable int id){
        storageService.deleteStoragebyid(id);
    }

}
