package start.diliveryshop.model.Storage.Mapper;

import start.diliveryshop.model.Storage.DTO.StorageCreateDTO;
import start.diliveryshop.model.Storage.DTO.StorageResponceDTO;
import start.diliveryshop.model.Storage.Storage;

public class StorageMapper {

    public static Storage convert_StorageCreateDTO_TO_Storage(StorageCreateDTO storageCreateDTO){
        return new Storage(storageCreateDTO.getStorage_name());
    }

    public static StorageResponceDTO convert_Storege_TO_StorageResponceDTO(Storage storage){
        return new StorageResponceDTO(storage.getId(), storage.getName());
    }
}
