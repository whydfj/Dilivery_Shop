package start.diliveryshop.model.OrderProduct.DTO;

import jakarta.validation.constraints.NotNull;
import start.diliveryshop.model.Orders.Orders;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Storage.Storage;

import java.math.BigDecimal;

public class OrderProductCreateDTO {

    @NotNull(message = "Поле является обязательным")
    private Integer valueProducts;

    @NotNull(message = "Поле является обязательным")
    private Integer orders_id;

    @NotNull(message = "Поле является обязательным")
    private Integer storage_id;

    @NotNull(message = "Поле является обязательным")
    private Integer product_id;

    public OrderProductCreateDTO(int valueProducts, Integer orders_id, Integer storage_id, Integer product_id) {
        this.valueProducts = valueProducts;
        this.orders_id = orders_id;
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public OrderProductCreateDTO() {
    }


    public int getValueProducts() {
        return valueProducts;
    }

    public void setValueProducts(int valueProducts) {
        this.valueProducts = valueProducts;
    }


    public Integer getOrders_id() {
        return orders_id;
    }

    public void setOrders_id(int orders_id) {
        this.orders_id = orders_id;
    }

    public Integer getStorage_id() {
        return storage_id;
    }

    public void setStorage_id(int storage_id) {
        this.storage_id = storage_id;
    }

    public Integer getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }
}
