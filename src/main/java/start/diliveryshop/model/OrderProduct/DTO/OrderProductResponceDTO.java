package start.diliveryshop.model.OrderProduct.DTO;

import start.diliveryshop.model.Orders.Orders;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Storage.Storage;

import java.math.BigDecimal;

public class OrderProductResponceDTO {

    private int id;
    private int valueProducts;
    private BigDecimal priceDilivery;
    private int orders_id;
    private int storage_id;
    private int product_id;

    public OrderProductResponceDTO(int id, int valueProducts, BigDecimal priceDilivery, int orders_id, int storage_id, int product_id) {
        this.id = id;
        this.valueProducts = valueProducts;
        this.priceDilivery = priceDilivery;
        this.orders_id = orders_id;
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public OrderProductResponceDTO() {
    }

    public OrderProductResponceDTO(int valueProducts, BigDecimal priceDilivery, int orders_id, int storage_id, int product_id) {
        this.valueProducts = valueProducts;
        this.priceDilivery = priceDilivery;
        this.orders_id = orders_id;
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getValueProducts() {
        return valueProducts;
    }

    public void setValueProducts(int valueProducts) {
        this.valueProducts = valueProducts;
    }

    public BigDecimal getPriceDilivery() {
        return priceDilivery;
    }

    public void setPriceDilivery(BigDecimal priceDilivery) {
        this.priceDilivery = priceDilivery;
    }

    public int getOrders_id() {
        return orders_id;
    }

    public void setOrders_id(int orders_id) {
        this.orders_id = orders_id;
    }

    public int getStorage_id() {
        return storage_id;
    }

    public void setStorage_id(int storage_id) {
        this.storage_id = storage_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }
}
