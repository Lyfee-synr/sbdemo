package uit.csbu112.sbdemo.model;

import java.time.LocalDateTime;
import java.util.List;

public class CafeOrder {
    private Integer id;
    private String customerName;
    private List<OrderItem> items;
    private int totalPrice;
    private String status; // NEW, PAID, CANCELLED
    private LocalDateTime createdAt;

    public CafeOrder() {
    }

    public CafeOrder(Integer id,
                     String customerName,
                     List<OrderItem> items,
                     int totalPrice,
                     String status,
                     LocalDateTime createdAt) {
        this.id = id;
        this.customerName = customerName;
        this.items = items;
        this.totalPrice = totalPrice;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
