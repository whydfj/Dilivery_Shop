package start.diliveryshop.model.Storage.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StorageCreateDTO {

    @NotBlank(message = "Поле обязательно к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    private String storage_name;

    public StorageCreateDTO(String storage_name) {
        this.storage_name = storage_name;
    }

    public String getStorage_name() {
        return storage_name;
    }

    public void setStorage_name(String storage_name) {
        this.storage_name = storage_name;
    }
}
