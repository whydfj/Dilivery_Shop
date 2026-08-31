package start.diliveryshop.model.OrderProduct;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import start.diliveryshop.model.Orders.Orders;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Storage.Storage;

import java.math.BigDecimal;

@Entity
@Table(name = "order_products")
public class OrderProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "value_ordered_product",nullable = false)
    @NotNull(message = "Поле является обязательным")
        private int valueProducts;

    @Column(name = "price_dilivery", nullable = false)
    @NotNull(message = "Поле является обязательным")
        private BigDecimal priceDilivery;

    @ManyToOne
    @JoinColumn(name = "order_id",nullable = false)
    @NotNull(message = "Поле является обязательным")
        private Orders orders;

    @ManyToOne
    @JoinColumn(name = "storage_id",nullable = false)
    @NotNull(message = "Поле является обязательным")
        private Storage storage;

    @ManyToOne
    @JoinColumn(name = "product_id",nullable = false)
    @NotNull(message = "Поле является обязательным")
        private Product product;

    public OrderProduct(int id, int valueProducts, BigDecimal priceDilivery, Orders orders, Storage storage, Product product) {
        this.id = id;
        this.valueProducts = valueProducts;
        this.priceDilivery = priceDilivery;
        this.orders = orders;
        this.storage = storage;
        this.product = product;
    }

    public OrderProduct(int valueProducts, BigDecimal priceDilivery) {
        this.valueProducts = valueProducts;
        this.priceDilivery = priceDilivery;
    }

    public OrderProduct(int valueProducts, BigDecimal priceDilivery, Orders orders, Storage storage, Product product) {
        this.valueProducts = valueProducts;
        this.priceDilivery = priceDilivery;
        this.orders = orders;
        this.storage = storage;
        this.product = product;
    }

    public OrderProduct(int valueProducts) {
        this.valueProducts = valueProducts;
    }

    public OrderProduct() {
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

    public Orders getOrders() {
        return orders;
    }

    public void setOrders(Orders orders) {
        this.orders = orders;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
