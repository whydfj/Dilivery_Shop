package start.diliveryshop.model.User.DTO;

import jakarta.validation.constraints.*;

public class UserCreateDTO {

    @Size(max = 30, message = "Поле имеет ограничение в 30 символов")
    private String username;

    @NotNull(message = "Поле обязательно к заполнению")
    @Min(value = 15, message = "Приложение доступно с 16 лет")
    @Max(value = 100, message = "Напишите верный возраст")
    private int age;

    @NotBlank(message = "Почта обязательна к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @Email(message = "Недопустимый формат записи")
    private String email;

    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @NotBlank(message = "Поле обязательно к заполнению")
    private String adress;

    @Size(max = 20, message = "Поле имеет ограничение в 20 символов")
    @NotBlank(message = "Поле обязательно к заполнению")
    private String phone;

    public UserCreateDTO(String username, int age, String email, String adress, String phone) {
        this.username = username;
        this.age = age;
        this.email = email;
        this.adress = adress;
        this.phone = phone;
    }

    public UserCreateDTO() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
