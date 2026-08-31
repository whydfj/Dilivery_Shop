package start.diliveryshop.model.StorageProduct.Repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Storage.Storage;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.util.List;
import java.util.Optional;

@Repository
public interface StorageProductRepository extends JpaRepository<StorageProduct,Integer> {

    Optional<StorageProduct> findStorageProductByStorageAndProduct(Storage storage, Product product);

    List<StorageProduct> findStorageProductByStorage(Storage storage);

    List<StorageProduct> findStorageProductByProduct(Product product);
}
