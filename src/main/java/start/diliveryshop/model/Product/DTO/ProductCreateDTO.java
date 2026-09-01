package start.diliveryshop.model.Product.DTO;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class ProductCreateDTO {

    @NotBlank(message = "Поле обязательно к заполнению")
    @Size(max = 100, message = "Поле имеет ограничение в 100 символов")
    private String name;

    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal cost_price;

    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal price_product;

    public ProductCreateDTO(String name, BigDecimal cost_price, BigDecimal price_product) {
        this.name = name;
        this.cost_price = cost_price;
        this.price_product = price_product;
    }

    public ProductCreateDTO() {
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

    public @NotNull(message = "Поле обязательно к заполнению") BigDecimal getCost_price() {
        return cost_price;
    }

    public void setCost_price(@NotNull(message = "Поле обязательно к заполнению") BigDecimal cost_price) {
        this.cost_price = cost_price;
    }
}
