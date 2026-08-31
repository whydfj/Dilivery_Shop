package start.diliveryshop.model.Product.DTO;

import java.math.BigDecimal;

public class ProductResponceDTO {
    private int id;
    private String name;
    private BigDecimal price_product;

    public ProductResponceDTO(int id, String name, BigDecimal price_product) {
        this.id = id;
        this.name = name;
        this.price_product = price_product;
    }

    public ProductResponceDTO() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice_product() {
        return price_product;
    }

    public void setPrice_product(BigDecimal price_product) {
        this.price_product = price_product;
    }
}
