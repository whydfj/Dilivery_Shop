package start.diliveryshop.model.Orders.DTO;

import java.math.BigDecimal;

public class OrderRespondeCostPriceDTO {

    private BigDecimal cost_Prcie;
    private BigDecimal all_Price;

    public OrderRespondeCostPriceDTO(BigDecimal cost_Prcie, BigDecimal all_Price) {
        this.cost_Prcie = cost_Prcie;
        this.all_Price = all_Price;
    }

    public OrderRespondeCostPriceDTO() {
    }

    public BigDecimal getCost_Prcie() {
        return cost_Prcie;
    }

    public void setCost_Prcie(BigDecimal cost_Prcie) {
        this.cost_Prcie = cost_Prcie;
    }

    public BigDecimal getAll_Price() {
        return all_Price;
    }

    public void setAll_Price(BigDecimal all_Price) {
        this.all_Price = all_Price;
    }
}
