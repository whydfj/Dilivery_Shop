package start.diliveryshop.model.Storage;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "storage")
public class Storage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "storeage_name", nullable = false, length = 100)
    @NotBlank(message = "Поле обязательно к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    private String name;

    @OneToMany(mappedBy = "storage", cascade = CascadeType.ALL)
    List<OrderProduct> orderProducts = new ArrayList<>();

    @OneToMany(mappedBy = "storage", cascade = CascadeType.ALL)
    List<StorageProduct> storageProductList = new ArrayList<>();

    public List<OrderProduct> getOrderProducts() {
        return orderProducts;
    }

    public void setOrderProducts(List<OrderProduct> orderProducts) {
        this.orderProducts = orderProducts;
    }

    public List<StorageProduct> getStorageProductList() {
        return storageProductList;
    }

    public void setStorageProductList(List<StorageProduct> storageProductList) {
        this.storageProductList = storageProductList;
    }

    public Storage(String name) {
        this.name = name;
    }

    public Storage(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public Storage() {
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
}
