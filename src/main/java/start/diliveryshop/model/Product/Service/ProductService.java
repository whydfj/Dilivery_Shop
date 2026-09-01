package start.diliveryshop.model.Product.Service;

import org.springframework.stereotype.Service;
import start.diliveryshop.model.Product.DTO.*;
import start.diliveryshop.model.Product.Exception.ProductExceptionNotFound;
import start.diliveryshop.model.Product.Mapper.ProductMapper;
import start.diliveryshop.model.Product.Product;
import start.diliveryshop.model.Product.Repository.ProductRepository;


import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponceDTO createProduct(ProductCreateDTO productCreateDTO){
        Product product = ProductMapper.convert_ProductCreateDTO_TO_Product(productCreateDTO);
        if(product.getCost_price().compareTo(product.getPrice_product())>=0){
            throw new IllegalArgumentException("Продажная цена не может быть меньше закупной цены");
        }
        return ProductMapper.convert_Product_TO_ProductResponceDTO(productRepository.save(product));
    }

    public ProductResponceDTO findProductById(int id){
        Product product = productRepository.findById(id).orElseThrow(() -> new ProductExceptionNotFound("Продукт с таким id"+id+" не найден"));
        return ProductMapper.convert_Product_TO_ProductResponceDTO(product);
    }

    public List<ProductResponceDTO> findAllProduct(){
        List<Product> products = productRepository.findAll();
        List<ProductResponceDTO> productsResponceDTO = new ArrayList<>();
        for(Product product: products){
            productsResponceDTO.add(ProductMapper.convert_Product_TO_ProductResponceDTO(product));
        }
        return productsResponceDTO;
    }

    public ProductResponceDTO updateNameProduct(ProductUpdateNameDTO productUpdateNameDTO, int id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductExceptionNotFound("Продукт с таким id"+id+" не найден"));
        product.setName(productUpdateNameDTO.getName());
        return ProductMapper.convert_Product_TO_ProductResponceDTO(product);
    }

    public ProductResponceDTO updatePriceProduct(ProductUpdatePriceDTO productUpdatePriceDTO, int id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductExceptionNotFound("Продукт с таким id"+id+" не найден"));
        product.setPrice_product(productUpdatePriceDTO.getPrice_product());
        if(product.getCost_price().compareTo(product.getPrice_product())>=0){
            throw new IllegalArgumentException("Продажная цена не может быть меньше закупной цены");
        }
        return ProductMapper.convert_Product_TO_ProductResponceDTO(product);
    }

    public ProductResponceDTO updatePriceCostProduct(ProductUpdatePriceCostDTO productUpdatePriceCostDTOPriceDTO, int id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductExceptionNotFound("Продукт с таким id"+id+" не найден"));
        product.setCost_price(productUpdatePriceCostDTOPriceDTO.getPrice_Cost());

        if(product.getCost_price().compareTo(product.getPrice_product())>=0){
            throw new IllegalArgumentException("Продажная цена не может быть меньше закупной цены");
        }
        return ProductMapper.convert_Product_TO_ProductResponceDTO(productRepository.save(product));
    }

    public void deleteProduct(int id){
        Product product = productRepository.findById(id).orElseThrow(()-> new ProductExceptionNotFound("Продукт с таким id"+id+" не найден"));
        productRepository.delete(product);
    }






}
