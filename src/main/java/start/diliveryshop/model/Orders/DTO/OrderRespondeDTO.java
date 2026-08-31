package start.diliveryshop.model.Orders.DTO;

import org.hibernate.mapping.List;

import java.math.BigDecimal;

public class OrderRespondeDTO {
    private int orderId;
    private int user_id;
    private BigDecimal price;
    private String name_user;

    public OrderRespondeDTO(int orderId, int user_id, BigDecimal price, String name_user) {
        this.orderId = orderId;
        this.user_id = user_id;
        this.price = price;
        this.name_user = name_user;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getName_user() {
        return name_user;
    }

    public void setName_user(String name_user) {
        this.name_user = name_user;
    }
}
