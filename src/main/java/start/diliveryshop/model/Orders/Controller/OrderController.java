package start.diliveryshop.model.Orders.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.Orders.DTO.OrderCreateDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeCostPriceDTO;
import start.diliveryshop.model.Orders.DTO.OrderRespondeDTO;
import start.diliveryshop.model.Orders.DTO.OrderSwitchUserDTO;
import start.diliveryshop.model.Orders.Mapper.OrderMapper;
import start.diliveryshop.model.Orders.Orders;
import start.diliveryshop.model.Orders.Service.OrderService;

import java.util.List;

@Tag(name = "Оформление заказа, присваивать пользователю")
@RestController
public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders/{id}")
    @Operation(summary = "Получить заказ пользователя по id", description = "возвращает полный список заказов")
    public ResponseEntity<OrderRespondeDTO> findById(@PathVariable int id){
        return ResponseEntity.ok(orderService.findById(id));
    }

    @GetMapping("/orders")
    @Operation(summary = "Получить все заказы пользователей", description = "возвращает полный список заказов пользователей")
    public List<OrderRespondeDTO> findAll(){
        return orderService.findAll();
    }

    @GetMapping("/orders/users/{id}")
    @Operation(summary = "Получить заказы по id пользователя", description = "возвращает заказы по пользователю")
    public ResponseEntity<List<OrderRespondeDTO>> findByUserId(@PathVariable int id){
        return ResponseEntity.ok(orderService.findByUserId(id));
    }

    @PostMapping("/orders/create")
    @Operation(summary = "Добавление заказа пользователю", description = "цена заказа будет автоматически меняться с добавлением или удалением списка продуктов заказа OrderProducts")
    public ResponseEntity<OrderRespondeDTO> createNewOrder(@Valid @RequestBody OrderCreateDTO dto){
        return ResponseEntity.ok(orderService.createOrder(dto));
    }


    @PutMapping("/order/user/{id}")
    @Operation(summary = "изменение id юзера")
    public ResponseEntity<OrderRespondeDTO> updateOrderBYswitchUser(@Valid @RequestBody OrderSwitchUserDTO dto,@PathVariable int id){
        return ResponseEntity.ok(orderService.uppdateUser(dto, id));
    }

    @GetMapping("/orders/user/{id}/cost")
    @Operation(summary = "Высчитывание зароботка по заказам юзера")
    public ResponseEntity<List<OrderRespondeCostPriceDTO>> findByIdUserReturnCost(@PathVariable int id){
        return ResponseEntity.ok(orderService.findByIdUserIdReturnCostPrice(id));
    }

    @GetMapping("order/{id}/user/cost")
    @Operation(summary =  "Высчитывание зароботка по заказу")
    public ResponseEntity<OrderRespondeCostPriceDTO> findByIdReturnCost(@PathVariable int id){
        return ResponseEntity.ok(orderService.findByIDReturnCostPrice(id));
    }

}

