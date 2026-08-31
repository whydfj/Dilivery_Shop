package start.diliveryshop.model.Orders.DTO;

import jakarta.validation.constraints.NotNull;
import start.diliveryshop.model.User.User;

import java.math.BigDecimal;

public class OrderCreateDTO {
    @NotNull(message = "Поле обязательно к заполнению")
    private int user_id;

    public OrderCreateDTO(int user_id) {
        this.user_id = user_id;
    }

    public OrderCreateDTO() {
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
}
