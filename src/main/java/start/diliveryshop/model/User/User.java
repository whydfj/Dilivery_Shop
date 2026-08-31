package start.diliveryshop.model.User;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.boot.context.properties.bind.DefaultValue;
import start.diliveryshop.model.Orders.Orders;

import java.util.ArrayList;
import java.util.List;

@Table(name = "user")
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", length = 30)
    @Size(max = 30, message = "Поле имеет ограничение в 30 символов")
    private String username;

    @Column(nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    @Min(value = 15, message = "Приложение доступно с 16 лет")
    @Max(value = 100, message = "Напишите верный возраст")
    private int age;

    @Column(unique = true, length = 100, nullable = false)
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @Email(message = "Недопустимый формат записи")
    private String email;

    @Column(nullable = false, length = 100)
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    @NotBlank(message = "Поле обязательно к заполнению")
    private String adress;

    @Column(unique = true, nullable = false,name = "phone_number", length = 20)
    @Size(max = 20, message = "Поле имеет ограничение в 20 символов")
    @NotBlank(message = "Поле обязательно к заполнению")
    private String phone;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    List<Orders> ordersList = new ArrayList<>();

    public User(String username, int age, String email, String adress, String phone) {
        this.username = username;
        this.age = age;
        this.email = email;
        this.adress = adress;
        this.phone = phone;
    }

    public User() {
    }

    public List<Orders> getOrdersList() {
        return ordersList;
    }

    public void setOrdersList(List<Orders> ordersList) {
        this.ordersList = ordersList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
