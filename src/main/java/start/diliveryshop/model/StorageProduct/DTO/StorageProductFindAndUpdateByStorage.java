package start.diliveryshop.model.StorageProduct.DTO;

public class StorageProductFindAndUpdateByStorage {
    private int storage_id;

    public StorageProductFindAndUpdateByStorage(int storage_id) {
        this.storage_id = storage_id;
    }

    public StorageProductFindAndUpdateByStorage() {
    }

    public int getStorage_id() {
        return storage_id;
    }

    public void setStorage_id(int storage_id) {
        this.storage_id = storage_id;
    }
}
