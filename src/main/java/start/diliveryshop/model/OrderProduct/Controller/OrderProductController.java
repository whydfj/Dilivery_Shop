package start.diliveryshop.model.OrderProduct.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.OrderProduct.DTO.OrderProductCreateDTO;
import start.diliveryshop.model.OrderProduct.DTO.OrderProductResponceDTO;
import start.diliveryshop.model.OrderProduct.Service.OrderProductService;

import java.util.List;

@Tag(name = "Список продуктов в заказе")
@RestController
public class OrderProductController {
    private OrderProductService orderProductService;

    public OrderProductController(OrderProductService orderProductService) {
        this.orderProductService = orderProductService;
    }

    @PostMapping("orderProduct/")
    @Operation(summary = "Создать список заказа")
    public ResponseEntity<OrderProductResponceDTO> createNewOrderProduct(@Valid @RequestBody OrderProductCreateDTO dto){
        return ResponseEntity.ok(orderProductService.saveOrderProduct(dto));
    }

    @GetMapping("ordersProduct/")
    @Operation(summary = "Вывести все списки заказов")
    public ResponseEntity<List<OrderProductResponceDTO>> findall(){
        return ResponseEntity.ok(orderProductService.findall());
    }

    @GetMapping("orderProduct/{id}")
    @Operation(summary = "Вывести список заказа по id")
    public ResponseEntity<OrderProductResponceDTO> findOrderProductByID(@PathVariable int id){
        return ResponseEntity.ok(orderProductService.findById(id));
    }

    @DeleteMapping("orderProduct/{id}")
    @Operation(summary = "Удалить список заказа по id")
    public void deleteOrderProductById(@PathVariable int id){
        orderProductService.deleteOrderProductById(id);
    }

}
