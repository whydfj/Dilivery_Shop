package start.diliveryshop.model.StorageProduct.DTO;

public class StorageProductResponceDTO {

    private int id;
    private int valueProduct;
    private int storage_id;
    private int product_id;

    public StorageProductResponceDTO(int id, int valueProduct, int storage_id, int product_id) {
        this.id = id;
        this.valueProduct = valueProduct;
        this.storage_id = storage_id;
        this.product_id = product_id;
    }

    public StorageProductResponceDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getValueProduct() {
        return valueProduct;
    }

    public void setValueProduct(int valueProduct) {
        this.valueProduct = valueProduct;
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
