package start.diliveryshop.model.OrderProduct.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.Orders.Controller.OrderController;

@Repository
public interface OrderProductRepository extends JpaRepository<OrderProduct,Integer> {
}
