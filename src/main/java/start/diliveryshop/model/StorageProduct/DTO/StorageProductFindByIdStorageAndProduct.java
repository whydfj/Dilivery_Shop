package start.diliveryshop.model.StorageProduct.DTO;

public class StorageProductFindByIdStorageAndProduct {
    private int storage_id;
    private int product_id;

    public StorageProductFindByIdStorageAndProduct(int storage_id, int product_id) {
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public StorageProductFindByIdStorageAndProduct() {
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
