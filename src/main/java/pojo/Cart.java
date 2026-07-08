package pojo;

import java.util.Date;
import java.util.List;

public class Cart {

    private int id;
    private int userId;
    private Date date;
    private List<CartItem> products;

    public Cart() {}

    public Cart(int userId, List<CartItem> products) {
        this.userId = userId;
        this.products = products;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public List<CartItem> getProducts() { return products; }
    public void setProducts(List<CartItem> products) { this.products = products; }

    @Override
    public String toString() {
        return "Cart{" +
                "id=" + id +
                ", userId=" + userId +
                ", products=" + products +
                '}';
    }
}