package start.diliveryshop.model.Product.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProductUpdateNameDTO {

    @NotBlank(message = "Поле обязательно к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    private String name;

    public ProductUpdateNameDTO(String name) {
        this.name = name;
    }

    public ProductUpdateNameDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
