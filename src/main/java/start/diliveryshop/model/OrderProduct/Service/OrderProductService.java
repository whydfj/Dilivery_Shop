package start.diliveryshop.model.OrderProduct.Service;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.OrderProduct.DTO.OrderProductCreateDTO;
import start.diliveryshop.model.OrderProduct.DTO.OrderProductResponceDTO;
import start.diliveryshop.model.OrderProduct.Exception.OrderProductExeptionNotFound;
import start.diliveryshop.model.OrderProduct.Mapper.OrderProductMapper;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.OrderProduct.Repository.OrderProductRepository;
import start.diliveryshop.model.Orders.Exception.OrderExceptionNotFound;
import start.diliveryshop.model.Orders.Repository.OrderRepository;
import start.diliveryshop.model.Orders.Service.OrderService;
import start.diliveryshop.model.Product.Exception.ProductExceptionNotFound;
import start.diliveryshop.model.Product.Repository.ProductRepository;
import start.diliveryshop.model.Storage.Exception.StorageExceptionNotFound;
import start.diliveryshop.model.Storage.Repository.StorageRepository;
import start.diliveryshop.model.StorageProduct.DTO.StorageProductCreateDTO;
import start.diliveryshop.model.StorageProduct.DTO.StorageProductUpdateValue;
import start.diliveryshop.model.StorageProduct.Service.StorageProductService;
import start.diliveryshop.model.StorageProduct.StorageProduct;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderProductService {

    @Value("${PriceTimeDilivery}")
    private int PriceTimeDilivery;
    private OrderService orderService;
    private StorageProductService storageProductService;
    private ProductRepository productRepository;
    private StorageRepository storageRepository;
    private OrderRepository orderRepository;
    private OrderProductRepository orderProductRepository;

    public OrderProductService(OrderService orderService, StorageProductService storageProductService, ProductRepository productRepository, StorageRepository storageRepository, OrderRepository orderRepository, OrderProductRepository orderProductRepository) {
        this.orderService = orderService;
        this.storageProductService = storageProductService;
        this.productRepository = productRepository;
        this.storageRepository = storageRepository;
        this.orderRepository = orderRepository;
        this.orderProductRepository = orderProductRepository;
    }

    @Transactional
    public OrderProductResponceDTO saveOrderProduct(OrderProductCreateDTO orderProductCreateDTO){
        int order_id = orderProductCreateDTO.getOrders_id();
        int storage_id = orderProductCreateDTO.getStorage_id();
        int product_id = orderProductCreateDTO.getProduct_id();
        OrderProduct orderProduct = OrderProductMapper.convert_OrderProductCreateDTO_TO_OrderProduct(orderProductCreateDTO);
        orderProduct.setOrders(orderRepository.findById(order_id).orElseThrow(() -> new OrderExceptionNotFound("Нет заказа с id = " + order_id)));
        orderProduct.setStorage(storageRepository.findById(storage_id).orElseThrow(()-> new StorageExceptionNotFound("Нет склада с id = " + storage_id)));
        orderProduct.setProduct(productRepository.findById(product_id).orElseThrow(()-> new ProductExceptionNotFound("Нет продукта с id = " + product_id)));
        orderProduct.setPriceDilivery(BigDecimal.valueOf((orderProduct.getValueProducts() * 3) + PriceTimeDilivery));

        StorageProductUpdateValue storageProductUpdateValue = new StorageProductUpdateValue(orderProductCreateDTO.getValueProducts(),product_id,storage_id);
        storageProductService.updateSubtractValueByIdProductAndStorage(storageProductUpdateValue);

        OrderProduct orderProductSaved = orderProductRepository.save(orderProduct);

        orderService.recalculateOrderPrice(order_id);

        return OrderProductMapper.convert_OrderProduct_TO_OrderProductResponceDTO(orderProductSaved);
    }

    @Transactional(readOnly = true)
    public OrderProductResponceDTO findById(int id){
        return OrderProductMapper.convert_OrderProduct_TO_OrderProductResponceDTO(orderProductRepository.findById(id)
                .orElseThrow(()-> new OrderProductExeptionNotFound("Список заказа по id = " + id + "отсутствует")));
    }

    @Transactional(readOnly = true)
    public List<OrderProductResponceDTO> findall(){
        List<OrderProduct> orderProductList = orderProductRepository.findAll();
        List<OrderProductResponceDTO> orderProductResponceDTOList = new ArrayList<>();

        for(OrderProduct orderProduct: orderProductList){
            orderProductResponceDTOList.add(OrderProductMapper.convert_OrderProduct_TO_OrderProductResponceDTO(orderProduct));
        }

        return orderProductResponceDTOList;
    }

    @Transactional
    public void deleteOrderProductById(int id){
        OrderProduct orderProduct = orderProductRepository.findById(id).orElseThrow(()->new OrderProductExeptionNotFound("Список заказа по id = " + id + " отсутствует"));
        int product_id = orderProduct.getProduct().getId();
        int storage_id = orderProduct.getStorage().getId();
        int order_id = orderProduct.getOrders().getId();
        StorageProductUpdateValue storageProductUpdateValue = new StorageProductUpdateValue(orderProduct.getValueProducts(),product_id,storage_id);
        storageProductService.updateAddValueByIdProductAndStorage(storageProductUpdateValue);

        orderProductRepository.delete(orderProduct);
        orderProductRepository.flush();

        orderService.recalculateOrderPrice(order_id);
    }



}
