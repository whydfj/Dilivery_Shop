package start.diliveryshop.model.Orders.DTO;

import jakarta.validation.constraints.NotNull;

public class OrderSwitchUserDTO {
    @NotNull(message = "Поле является обязательным")
    private Integer new_User_id;

    public OrderSwitchUserDTO(Integer newUser_id) {
        new_User_id = newUser_id;
    }

    public OrderSwitchUserDTO() {
    }

    public Integer getNew_User_id() {
        return new_User_id;
    }

    public void setNew_User_id(Integer new_User_id) {
        this.new_User_id = new_User_id;
    }
}
