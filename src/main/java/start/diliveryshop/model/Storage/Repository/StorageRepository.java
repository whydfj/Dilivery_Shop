package start.diliveryshop.model.Storage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import start.diliveryshop.model.Storage.Storage;

@Repository
public interface StorageRepository extends JpaRepository<Storage,Integer> {
}
