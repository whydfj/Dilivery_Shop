package start.diliveryshop.model.Orders.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import start.diliveryshop.model.Orders.Orders;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Integer> {
}
