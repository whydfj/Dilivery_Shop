package start.diliveryshop.model.Orders.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.OrderProduct.Service.OrderProductService;
import start.diliveryshop.model.Orders.DTO.OrderCreateDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeDTO;
import start.diliveryshop.model.Orders.DTO.OrderSwitchUserDTO;
import start.diliveryshop.model.Orders.Exception.OrderExceptionNotFound;
import start.diliveryshop.model.Orders.Mapper.OrderMapper;
import start.diliveryshop.model.Orders.Orders;
import start.diliveryshop.model.Orders.Repository.OrderRepository;
import start.diliveryshop.model.User.Exception.UserExeptionNotFound;
import start.diliveryshop.model.User.Repository.UserRepository;
import start.diliveryshop.model.User.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public OrderRespondeDTO findById(int id) {
        Orders orders = orderRepository.findById(id).orElseThrow(()-> new OrderExceptionNotFound("Нет заказа с id="+id));
        return OrderMapper.convert_Orders_To_OrderRespondeDTO(orders);
    }

    @Transactional(readOnly = true)
    public List<OrderRespondeDTO> findAll(){
        List<Orders> ordersList = orderRepository.findAll();
        List<OrderRespondeDTO> orderRespondeDTOList = new ArrayList<>();
        for(Orders orders: ordersList){
            orderRespondeDTOList.add(OrderMapper.convert_Orders_To_OrderRespondeDTO(orders));
        }
        return orderRespondeDTOList;
    }

    @Transactional(readOnly = true)
    public List<OrderRespondeDTO> findByUserId(int id) {
        User user = userRepository.findById(id).orElseThrow(()-> new UserExeptionNotFound("Пользователя с id= " + id + " нет"));
        List<Orders> ordersList = user.getOrdersList();
        List<OrderRespondeDTO> orderRespondeDTOList = new ArrayList<>();
        for(Orders orders: ordersList){
            orderRespondeDTOList.add(OrderMapper.convert_Orders_To_OrderRespondeDTO(orders));
        }
        return orderRespondeDTOList;
    }

    @Transactional
    public OrderRespondeDTO uppdateUser(OrderSwitchUserDTO orderSwitchUserDTO, int id){
        int user_id = orderSwitchUserDTO.getNew_User_id();
        User user = userRepository.findById(user_id).orElseThrow(()-> new UserExeptionNotFound("Пользователя с id = "+ user_id +" нет"));
        Orders order = orderRepository.findById(id).orElseThrow(() -> new OrderExceptionNotFound("Заказа не существует с id = "+ id));
        order.setUser(user);
        orderRepository.save(order);
        return OrderMapper.convert_Orders_To_OrderRespondeDTO(order);
    }

    @Transactional
    public OrderRespondeDTO createOrder(OrderCreateDTO orderCreateDTO){
        int user_id = orderCreateDTO.getUser_id();
        User user = userRepository.findById(user_id).orElseThrow(() -> new UserExeptionNotFound("Пользователя с id = "+ user_id +" нет"));
        Orders orders = new Orders(user, BigDecimal.ZERO);

        return OrderMapper.convert_Orders_To_OrderRespondeDTO(orderRepository.save(orders));
    }

    @Transactional
    public void recalculateOrderPrice(int order_Id){
        Orders order = orderRepository.findById(order_Id).orElseThrow(() -> new OrderExceptionNotFound("Заказа не существует с id = "+ order_Id));
        List<OrderProduct> orderProductList = order.getOrderProducts();

        BigDecimal total = BigDecimal.ZERO;
        for(OrderProduct orderProduct: orderProductList){
            total = total.add(orderProduct.getPriceDilivery());
            BigDecimal productCost = orderProduct.getProduct().getPrice_product()
                    .multiply(BigDecimal.valueOf(orderProduct.getValueProducts()));
            total = total.add(productCost);
        }
        order.setPrice_all(total);
        orderRepository.save(order);
    }

}
