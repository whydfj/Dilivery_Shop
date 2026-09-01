package start.diliveryshop.model.Product.Mapper;

import start.diliveryshop.model.Product.DTO.ProductCreateDTO;
import start.diliveryshop.model.Product.DTO.ProductResponceDTO;
import start.diliveryshop.model.Product.DTO.ProductUpdateNameDTO;
import start.diliveryshop.model.Product.Product;

public class ProductMapper {

    public static Product convert_ProductCreateDTO_TO_Product(ProductCreateDTO productCreateDTO){
        return new Product(productCreateDTO.getName(),productCreateDTO.getPrice_product(), productCreateDTO.getCost_price());
    }

    public static ProductResponceDTO convert_Product_TO_ProductResponceDTO(Product product){
        return new ProductResponceDTO(product.getId(), product.getName(), product.getPrice_product(), product.getCost_price());
    }

}
