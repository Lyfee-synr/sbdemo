package uit.csbu112.sbdemo.dto;

import java.util.List;

public class CreateOrderRequest {

    private String customerName;
    private List<Item> items;

    public static class Item {
        private Integer drinkId;
        private int quantity;

        public Item() {
        }

        public Item(Integer drinkId, int quantity) {
            this.drinkId = drinkId;
            this.quantity = quantity;
        }

        public Integer getDrinkId() {
            return drinkId;
        }

        public void setDrinkId(Integer drinkId) {
            this.drinkId = drinkId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

    public CreateOrderRequest() {
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }
}
