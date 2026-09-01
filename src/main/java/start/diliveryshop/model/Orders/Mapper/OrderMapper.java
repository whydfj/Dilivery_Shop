package start.diliveryshop.model.Orders.Mapper;

import start.diliveryshop.model.Orders.DTO.OrderRespondeCostPriceDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeDTO;
import start.diliveryshop.model.Orders.Orders;

public class OrderMapper {
    public static OrderRespondeDTO convert_Orders_To_OrderRespondeDTO(Orders orders) {
        return new OrderRespondeDTO(orders.getId(),orders.getUser().getId(),orders.getPrice_all(),orders.getUser().getUsername());
    }

    public static OrderRespondeCostPriceDTO convert_Orders_To_OrderRespondeCostPriceDTO(Orders orders){
        return new OrderRespondeCostPriceDTO(orders.getCost_Prcie(), orders.getPrice_all());
    }
}
