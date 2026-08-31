package start.diliveryshop.model.Orders.Mapper;

import start.diliveryshop.model.Orders.DTO.OrderCreateDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeDTO;
import start.diliveryshop.model.Orders.Orders;

public class OrderMapper {
    public static OrderRespondeDTO convert_Orders_To_OrderRespondeDTO(Orders orders) {
        return new OrderRespondeDTO(orders.getId(),orders.getUser().getId(),orders.getPrice_all(),orders.getUser().getUsername());
    }
}
