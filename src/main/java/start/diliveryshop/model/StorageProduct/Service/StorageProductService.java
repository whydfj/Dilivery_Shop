package start.diliveryshop.model.StorageProduct.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.Product.Exception.ProductExceptionNotFound;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Product.Repository.ProductRepository;
import start.diliveryshop.model.Storage.Exception.StorageExceptionNotFound;
import start.diliveryshop.model.Storage.Repository.StorageRepository;
import start.diliveryshop.model.Storage.Storage;
import start.diliveryshop.model.StorageProduct.DTO.*;
import start.diliveryshop.model.StorageProduct.Exception.StorageProductExceptionNotFound;
import start.diliveryshop.model.StorageProduct.Mapper.StorageProductMapper;
import start.diliveryshop.model.StorageProduct.Repository.StorageProductRepository;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StorageProductService {
    private StorageProductRepository storageProductRepository;
    private StorageRepository storageRepository;
    private ProductRepository productRepository;

    public StorageProductService(StorageProductRepository storageProductRepository, StorageRepository storageRepository, ProductRepository productRepository) {
        this.storageProductRepository = storageProductRepository;
        this.storageRepository = storageRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public StorageProductResponceDTO createStorageProduct(StorageProductCreateDTO storageProductCreateDTO){
        int storage_id = storageProductCreateDTO.getStorage_id();
        int product_id = storageProductCreateDTO.getProduct_id();
        Storage storage = storageRepository.findById(storage_id).orElseThrow(()-> new StorageExceptionNotFound("Склада с id = "+ storage_id + " нет"));
        Product product = productRepository.findById(product_id).orElseThrow(()-> new ProductExceptionNotFound("Продукта с id = "+ product_id + " нет"));

        Optional<StorageProduct> storageProduct1 = storageProductRepository.findStorageProductByStorageAndProduct(storage,product);
        if(storageProduct1.isPresent()){
            storageProduct1.get().setValueProduct(storageProduct1.get().getValueProduct() + storageProductCreateDTO.getValueProduct());
            return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProductRepository.save(storageProduct1.get()));
        }

        StorageProduct storageProduct = StorageProductMapper.convert_StorageProductCreateDTO_TO_StorageProduct(storageProductCreateDTO);

        storageProduct.setProduct(product);
        storageProduct.setStorage(storage);

        return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProductRepository.save(storageProduct));
    }

    @Transactional(readOnly = true)
    public StorageProductResponceDTO findById(int id){
        StorageProduct storageProduct = storageProductRepository.findById(id).orElseThrow(() -> new StorageProductExceptionNotFound("Хранилища товаров с id = "+ id + " нет"));
        return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProduct);
    }

    @Transactional(readOnly = true)
    public List<StorageProductResponceDTO> findAll(){
        List<StorageProduct> storageProductList = storageProductRepository.findAll();
        List<StorageProductResponceDTO> storageProductResponceDTOList = new ArrayList<>();

        for(StorageProduct storageProduct : storageProductList){
            storageProductResponceDTOList.add(StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProduct));
        }

        return storageProductResponceDTOList;
    }

    @Transactional
    public void deleteStorageProduct(int id){
        StorageProduct storageProduct = storageProductRepository.findById(id).orElseThrow(() -> new StorageProductExceptionNotFound("Хранилища товаров с id = "+ id + " нет"));
        storageProductRepository.delete(storageProduct);
    }



    //поиски)))
    @Transactional(readOnly = true)
    public List<StorageProductResponceDTO> findByidProduct(StorageProductFindAndUpdateByProduct storageProductFindAndUpdateByProduct){
        int product_id = storageProductFindAndUpdateByProduct.getProduct_id();
        Product product = productRepository.findById(product_id)
                .orElseThrow(()-> new ProductExceptionNotFound("Продукт с таким id =" + product_id + " не существует"));
        List<StorageProduct> storageProducts = storageProductRepository.findStorageProductByProduct(product);
        List<StorageProductResponceDTO> storageProductResponceDTOList = new ArrayList<>();

        for(StorageProduct storageProduct: storageProducts){
            storageProductResponceDTOList.add(StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProduct));
        }

        return storageProductResponceDTOList;
    }

    @Transactional(readOnly = true)
    public List<StorageProductResponceDTO> findByIdStorage(StorageProductFindAndUpdateByStorage storageProductFindAndUpdateByStorage){
        int storage_id = storageProductFindAndUpdateByStorage.getStorage_id();
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() -> new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        List<StorageProduct> storageProducts = storageProductRepository.findStorageProductByStorage(storage);
        List<StorageProductResponceDTO> storageProductResponceDTOList = new ArrayList<>();

        for(StorageProduct storageProduct: storageProducts){
            storageProductResponceDTOList.add(StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProduct));
        }

        return storageProductResponceDTOList;
    }

    @Transactional
    public StorageProductResponceDTO updateByIdStorage(StorageProductFindAndUpdateByStorage storageProductFindAndUpdateByStorage, int id){
        int storage_id = storageProductFindAndUpdateByStorage.getStorage_id();
        StorageProduct storageProduct = storageProductRepository.findById(id).orElseThrow(() -> new StorageProductExceptionNotFound("Хранилища товаров с id = "+ id + " нет"));
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() ->new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        storageProduct.setStorage(storage);
        return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(
                storageProductRepository.save(storageProduct)
        );
    }

    @Transactional
    public StorageProductResponceDTO updateByIdProduct(StorageProductFindAndUpdateByProduct storageProductFindAndUpdateByProduct, int id){
        int product_id = storageProductFindAndUpdateByProduct.getProduct_id();
        StorageProduct storageProduct = storageProductRepository.findById(id).orElseThrow(() -> new StorageProductExceptionNotFound("Хранилища товаров с id = "+ id + " нет"));
        Product product = productRepository.findById(product_id)
                .orElseThrow(() ->new ProductExceptionNotFound("Продукт с таким id = " + product_id + " не существует"));
        storageProduct.setProduct(product);
        return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(
                storageProductRepository.save(storageProduct)
        );
    }

    @Transactional(readOnly = true)
    public StorageProductResponceDTO findByIdProductAndStorage(StorageProductFindByIdStorageAndProduct storageProductFindByIdStorageAndProduct){
        int product_id = storageProductFindByIdStorageAndProduct.getProduct_id();
        Product product = productRepository.findById(product_id)
                .orElseThrow(() ->new ProductExceptionNotFound("Продукт с таким id = " + product_id + " не существует"));
        int storage_id = storageProductFindByIdStorageAndProduct.getStorage_id();
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() ->new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        Optional<StorageProduct> storageProduct = storageProductRepository.findStorageProductByStorageAndProduct(storage,product);
        if(storageProduct.isPresent()){
            return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProduct.get());
        }
        throw new StorageProductExceptionNotFound("товара с id = " + product_id + " на складе с id = " + storage_id + " нет");
    }

    @Transactional
    public StorageProductResponceDTO changeValueByIdProductAndStorage(StorageProductUpdateValue storageProductUpdateValue){
        int product_id = storageProductUpdateValue.getProduct_id();
        Product product = productRepository.findById(product_id)
                .orElseThrow(() ->new ProductExceptionNotFound("Продукт с таким id = " + product_id + " не существует"));
        int storage_id = storageProductUpdateValue.getStorage_id();
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() ->new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        Optional<StorageProduct> storageProduct = storageProductRepository.findStorageProductByStorageAndProduct(storage,product);
        if(storageProduct.isPresent()){
            StorageProduct storageProductChangeValue = storageProduct.get();
            storageProductChangeValue.setValueProduct(storageProductUpdateValue.getValue());
            return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProductChangeValue);
        }
        throw new StorageProductExceptionNotFound("товара с id = " + product_id + " на складе с id = " + storage_id + " нет");
    }

    @Transactional
    public StorageProductResponceDTO updateSubtractValueByIdProductAndStorage(StorageProductUpdateValue storageProductUpdateValue){
        int product_id = storageProductUpdateValue.getProduct_id();
        Product product = productRepository.findById(product_id)
                .orElseThrow(() ->new ProductExceptionNotFound("Продукт с таким id = " + product_id + " не существует"));
        int storage_id = storageProductUpdateValue.getStorage_id();
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() ->new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        Optional<StorageProduct> storageProduct = storageProductRepository.findStorageProductByStorageAndProduct(storage,product);
        if(storageProduct.isPresent()){
            StorageProduct storageProductChangeValue = storageProduct.get();
            if(storageProductUpdateValue.getValue() > storageProductChangeValue.getValueProduct()){
                throw new IllegalArgumentException("на складе с id = "+ storage_id + " количество продукта с id = " + product_id + " меньше чем вы передаете");
            }
            storageProductChangeValue.setValueProduct(storageProductChangeValue.getValueProduct() - storageProductUpdateValue.getValue());
            return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProductChangeValue);
        }
        throw new StorageProductExceptionNotFound("товара с id = " + product_id + " на складе с id = " + storage_id + " нет");
    }

    @Transactional
    public StorageProductResponceDTO updateAddValueByIdProductAndStorage(StorageProductUpdateValue storageProductUpdateValue){
        int product_id = storageProductUpdateValue.getProduct_id();
        Product product = productRepository.findById(product_id)
                .orElseThrow(() ->new ProductExceptionNotFound("Продукт с таким id = " + product_id + " не существует"));
        int storage_id = storageProductUpdateValue.getStorage_id();
        Storage storage = storageRepository.findById(storage_id)
                .orElseThrow(() ->new StorageExceptionNotFound("Склад с таким id = " + storage_id + " не существует"));
        Optional<StorageProduct> storageProduct = storageProductRepository.findStorageProductByStorageAndProduct(storage,product);
        if(storageProduct.isPresent()){
            StorageProduct storageProductChangeValue = storageProduct.get();
            storageProductChangeValue.setValueProduct(storageProductChangeValue.getValueProduct() + storageProductUpdateValue.getValue());
            return StorageProductMapper.convert_StorageProduct_TO_StorageProductResponceDTO(storageProductChangeValue);
        }
        throw new StorageProductExceptionNotFound("товара с id = " + product_id + " на складе с id = " + storage_id + " нет");
    }


}
