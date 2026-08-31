package start.diliveryshop.model.StorageProduct;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Storage.Storage;

@Entity
@Table(name = "storage_products",uniqueConstraints =
        @UniqueConstraint(columnNames = {"product_id", "storage_id"}))
public class StorageProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Version
    private Long version;

    @Column(name = "value_product", nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private Integer valueProduct;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "storage_id", nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private Storage storage;

    public StorageProduct(int id, Integer valueProduct, Product product, Storage storage) {
        this.id = id;
        this.valueProduct = valueProduct;
        this.product = product;
        this.storage = storage;
    }



    public StorageProduct(Integer valueProduct) {
        this.valueProduct = valueProduct;
    }

    public StorageProduct(Integer valueProduct, Product product, Storage storage) {
        this.valueProduct = valueProduct;
        this.product = product;
        this.storage = storage;
    }

    public StorageProduct() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Integer getValueProduct() {
        return valueProduct;
    }

    public void setValueProduct(Integer valueProduct) {
        this.valueProduct = valueProduct;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public Long getVersion() {
        return version;
    }
}
