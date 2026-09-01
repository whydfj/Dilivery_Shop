package start.diliveryshop.model.Orders.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.Orders.DTO.OrderCreateDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeCostPriceDTO;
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
        Orders orders = new Orders(user, BigDecimal.ZERO,BigDecimal.ZERO);

        return OrderMapper.convert_Orders_To_OrderRespondeDTO(orderRepository.save(orders));
    }

    @Transactional
    public void recalculateOrderPriceAndCostPrice(int order_Id){
        Orders order = orderRepository.findById(order_Id).orElseThrow(() -> new OrderExceptionNotFound("Заказа не существует с id = "+ order_Id));
        List<OrderProduct> orderProductList = order.getOrderProducts();

        BigDecimal total_cost = BigDecimal.ZERO;
        BigDecimal total = BigDecimal.ZERO;

        for(OrderProduct orderProduct: orderProductList){
            total = total.add(orderProduct.getPriceDilivery());
            total_cost = total_cost.add(orderProduct.getPriceDilivery().multiply(BigDecimal.valueOf(0.15)));

            BigDecimal productPrice = orderProduct.getProduct().getPrice_product()
                    .multiply(BigDecimal.valueOf(orderProduct.getValueProducts()));
            total = total.add(productPrice);

            BigDecimal productCost = orderProduct.getProduct().getCost_price().multiply(BigDecimal.valueOf(orderProduct.getValueProducts()));
            total_cost = total_cost.add(productPrice.subtract(productCost));
        }

        order.setCost_Prcie(total_cost);

        order.setPrice_all(total);
        orderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public List<OrderRespondeCostPriceDTO> findByIdUserIdReturnCostPrice(int id){
        User user = userRepository.findById(id).orElseThrow(() -> new UserExeptionNotFound("Пользователя с id = "+ id +" нет"));
        List<Orders> ordersList = user.getOrdersList();
        List<OrderRespondeCostPriceDTO> orderRespondeCostPriceDTOList= new ArrayList<>();

        for(Orders orders: ordersList){
            orderRespondeCostPriceDTOList.add(OrderMapper.convert_Orders_To_OrderRespondeCostPriceDTO(orders));
        }

        return orderRespondeCostPriceDTOList;
    }

    @Transactional(readOnly = true)
    public OrderRespondeCostPriceDTO findByIDReturnCostPrice(int id){
        Orders orders = orderRepository.findById(id).orElseThrow(() -> new OrderExceptionNotFound("Заказа не существует с id = "+ id));
        return OrderMapper.convert_Orders_To_OrderRespondeCostPriceDTO(orders);
    }




}
