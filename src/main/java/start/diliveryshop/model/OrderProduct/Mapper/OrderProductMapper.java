package start.diliveryshop.model.OrderProduct.Mapper;

import start.diliveryshop.model.OrderProduct.DTO.OrderProductCreateDTO;
import start.diliveryshop.model.OrderProduct.DTO.OrderProductResponceDTO;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.Orders.DTO.OrderRespondeDTO;
import start.diliveryshop.model.Product.Product;

public class OrderProductMapper {

    public static OrderProduct convert_OrderProductCreateDTO_TO_OrderProduct(OrderProductCreateDTO orderProductCreateDTO){
        return new OrderProduct(orderProductCreateDTO.getValueProducts());
    }

    public static OrderProductResponceDTO convert_OrderProduct_TO_OrderProductResponceDTO(OrderProduct orderProduct){
        return new OrderProductResponceDTO(
                orderProduct.getId(),
                orderProduct.getValueProducts(),
                orderProduct.getPriceDilivery(),
                orderProduct.getOrders().getId(),
                orderProduct.getStorage().getId(),
                orderProduct.getProduct().getId()
        );
    }


}
