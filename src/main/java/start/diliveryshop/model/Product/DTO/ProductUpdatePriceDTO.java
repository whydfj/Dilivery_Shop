package start.diliveryshop.model.Product.DTO;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ProductUpdatePriceDTO {

    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal price_product;

    public ProductUpdatePriceDTO(BigDecimal price_product) {
        this.price_product = price_product;
    }

    public ProductUpdatePriceDTO() {
    }

    public BigDecimal getPrice_product() {
        return price_product;
    }

    public void setPrice_product(BigDecimal price_product) {
        this.price_product = price_product;
    }
}
