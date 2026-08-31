package start.diliveryshop.model.User.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserUpdateEmailDTO {

    @NotBlank(message = "Почта обязательна к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @Email(message = "Недопустимый формат записи")
    private String email;

    public UserUpdateEmailDTO(String email) {
        this.email = email;
    }

    public UserUpdateEmailDTO() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
