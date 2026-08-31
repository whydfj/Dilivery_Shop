package start.diliveryshop.model.StorageProduct.DTO;

public class StorageProductUpdateValue {
    int value;
    int product_id;
    int storage_id;

    public StorageProductUpdateValue(int value, int product_id, int storage_id) {
        this.value = value;
        this.product_id = product_id;
        this.storage_id = storage_id;
    }

    public StorageProductUpdateValue() {
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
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
