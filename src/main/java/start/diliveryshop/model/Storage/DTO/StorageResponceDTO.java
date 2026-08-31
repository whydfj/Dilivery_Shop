package start.diliveryshop.model.Storage.DTO;

public class StorageResponceDTO {

    private int id;
    private String storage_name;

    public StorageResponceDTO(int id, String storage_name) {
        this.id = id;
        this.storage_name = storage_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStorage_name() {
        return storage_name;
    }

    public void setStorage_name(String storage_name) {
        this.storage_name = storage_name;
    }
}
