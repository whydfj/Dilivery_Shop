package start.diliveryshop.model.Product.DTO;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ProductUpdatePriceCostDTO {

    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal price_Cost;


    public ProductUpdatePriceCostDTO(BigDecimal price_Cost) {
        this.price_Cost = price_Cost;
    }

    public ProductUpdatePriceCostDTO() {
    }

    public BigDecimal getPrice_Cost() {
        return price_Cost;
    }

    public void setPrice_Cost(BigDecimal price_Cost) {
        this.price_Cost = price_Cost;
    }
}
