package uit.csbu112.sbdemo.model;

public class OrderItem {
    private Drink drink;
    private int quantity;
    private int linePrice; // drink.price * quantity

    public OrderItem() {
    }

    public OrderItem(Drink drink, int quantity) {
        this.drink = drink;
        this.quantity = quantity;
        this.linePrice = drink.getPrice() * quantity;
    }

    public Drink getDrink() {
        return drink;
    }

    public void setDrink(Drink drink) {
        this.drink = drink;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getLinePrice() {
        return linePrice;
    }

    public void setLinePrice(int linePrice) {
        this.linePrice = linePrice;
    }
}
