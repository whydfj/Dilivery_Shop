package start.diliveryshop.model.Product.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import start.diliveryshop.model.Product.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
