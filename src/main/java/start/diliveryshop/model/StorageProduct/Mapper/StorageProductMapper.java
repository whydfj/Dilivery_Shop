package start.diliveryshop.model.StorageProduct.Mapper;

import start.diliveryshop.model.StorageProduct.DTO.StorageProductCreateDTO;
import start.diliveryshop.model.StorageProduct.DTO.StorageProductResponceDTO;
import start.diliveryshop.model.StorageProduct.StorageProduct;

public class StorageProductMapper {

    public static StorageProduct convert_StorageProductCreateDTO_TO_StorageProduct(StorageProductCreateDTO storageProductCreateDTO){
        return new StorageProduct(storageProductCreateDTO.getValueProduct());
    }

    public static StorageProductResponceDTO convert_StorageProduct_TO_StorageProductResponceDTO(StorageProduct storageProduct){
        return new StorageProductResponceDTO(
                storageProduct.getId(),
                storageProduct.getValueProduct(),
                storageProduct.getProduct().getId(),
                storageProduct.getStorage().getId()
        );
    }

}
