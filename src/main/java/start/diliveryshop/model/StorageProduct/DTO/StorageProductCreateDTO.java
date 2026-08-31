package start.diliveryshop.model.StorageProduct.DTO;

import jakarta.validation.constraints.NotNull;

public class StorageProductCreateDTO {

    @NotNull(message = "Поле обязательно к заполнению")
    private Integer valueProduct;

    @NotNull(message = "Поле обязательно к заполнению")
    private Integer storage_id;

    @NotNull(message = "Поле обязательно к заполнению")
    private Integer product_id;

    public StorageProductCreateDTO(Integer valueProduct, Integer storage_id, Integer product_id) {
        this.valueProduct = valueProduct;
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public StorageProductCreateDTO() {
    }

    public Integer getValueProduct() {
        return valueProduct;
    }

    public void setValueProduct(Integer valueProduct) {
        this.valueProduct = valueProduct;
    }

    public Integer getStorage_id() {
        return storage_id;
    }

    public void setStorage_id(Integer storage_id) {
        this.storage_id = storage_id;
    }

    public Integer getProduct_id() {
        return product_id;
    }

    public void setProduct_id(Integer product_id) {
        this.product_id = product_id;
    }
}
