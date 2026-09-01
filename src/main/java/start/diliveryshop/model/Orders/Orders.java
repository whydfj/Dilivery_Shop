package start.diliveryshop.model.Orders;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import start.diliveryshop.model.OrderProduct.OrderProduct;
import start.diliveryshop.model.User.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private User user;

    @Column(name = "cost_price", nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal cost_Prcie;

    @Column(nullable = false)
    @NotNull(message = "Поле обязательно к заполнению")
    private BigDecimal price_all;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL)
    private List<OrderProduct> orderProducts = new ArrayList<>();


    public List<OrderProduct> getOrderProducts() {
        return orderProducts;
    }

    public void setOrderProducts(List<OrderProduct> orderProducts) {
        this.orderProducts = orderProducts;
    }

    public Orders(User user, BigDecimal price_all) {
        this.user = user;
        this.price_all = price_all;
    }

    public Orders(User user, BigDecimal cost_Prcie, BigDecimal price_all) {
        this.user = user;
        this.cost_Prcie = cost_Prcie;
        this.price_all = price_all;
    }

    public Orders() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public BigDecimal getPrice_all() {
        return price_all;
    }

    public void setPrice_all(BigDecimal price_all) {
        this.price_all = price_all;
    }

    public @NotNull(message = "Поле обязательно к заполнению") BigDecimal getCost_Prcie() {
        return cost_Prcie;
    }

    public void setCost_Prcie(@NotNull(message = "Поле обязательно к заполнению") BigDecimal cost_Prcie) {
        this.cost_Prcie = cost_Prcie;
    }
}
