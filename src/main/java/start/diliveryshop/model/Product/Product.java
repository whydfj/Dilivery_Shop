package start.diliveryshop.model.Product;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Table(name = "product")
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name_product", nullable = false, length = 100)
    @NotBlank(message = "Поле обязательно к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal price_product;

    @Column(nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal cost_price;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    List<OrderProduct> orderProducts = new ArrayList<>();

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    List<StorageProduct> storageProductList = new ArrayList<>();

    public List<OrderProduct> getOrderProducts() {
        return orderProducts;
    }

    public void setOrderProducts(List<OrderProduct> orderProducts) {
        this.orderProducts = orderProducts;
    }

    public Product(String name, BigDecimal price_product) {
        this.name = name;
        this.price_product = price_product;
    }

    public Product(String name, BigDecimal price_product, BigDecimal cost_price) {
        this.name = name;
        this.price_product = price_product;
        this.cost_price = cost_price;
    }

    public List<StorageProduct> getStorageProductList() {
        return storageProductList;
    }

    public void setStorageProductList(List<StorageProduct> storageProductList) {
        this.storageProductList = storageProductList;
    }

    public Product() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice_product() {
        return price_product;
    }

    public void setPrice_product(BigDecimal price_product) {
        this.price_product = price_product;
    }

    public @NotNull(message = "Поле обязательно к заполнению") BigDecimal getCost_price() {
        return cost_price;
    }

    public void setCost_price(@NotNull(message = "Поле обязательно к заполнению") BigDecimal cost_price) {
        this.cost_price = cost_price;
    }
}
