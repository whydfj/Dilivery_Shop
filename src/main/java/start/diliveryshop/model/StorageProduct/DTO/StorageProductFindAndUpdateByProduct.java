package start.diliveryshop.model.StorageProduct.DTO;

public class StorageProductFindAndUpdateByProduct {
    private int product_id;

    public StorageProductFindAndUpdateByProduct(int product_id) {
        this.product_id = product_id;
    }

    public StorageProductFindAndUpdateByProduct() {
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }
}
