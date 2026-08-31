package start.diliveryshop.model.User.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserUpdateAdressDTO {

    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @NotBlank(message = "Поле обязательно к заполнению")
    private String adress;

    public UserUpdateAdressDTO(String adress) {
        this.adress = adress;
    }

    public UserUpdateAdressDTO() {
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }
}
