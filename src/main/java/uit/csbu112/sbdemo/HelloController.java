package uit.csbu112.sbdemo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import uit.csbu112.sbdemo.dto.CreateOrderRequest;
import uit.csbu112.sbdemo.model.CafeOrder;
import uit.csbu112.sbdemo.model.Drink;
import uit.csbu112.sbdemo.model.OrderItem;

import java.time.LocalDateTime;
import java.util.*;

/**
 * API order nước cho quán cafe
 */
@RestController
@RequestMapping("/api")
public class HelloController {

    // menu đồ uống (fake data, in-memory)
    private static final Map<Integer, Drink> DRINK_MENU = new LinkedHashMap<>();
    // lưu order (in-memory)
    private static final Map<Integer, CafeOrder> ORDERS = new LinkedHashMap<>();
    private static int NEXT_ORDER_ID = 1;

    static {
        DRINK_MENU.put(1, new Drink(1, "Cà phê đen", 25000));
        DRINK_MENU.put(2, new Drink(2, "Cà phê sữa", 30000));
        DRINK_MENU.put(3, new Drink(3, "Trà đào", 35000));
        DRINK_MENU.put(4, new Drink(4, "Trà chanh", 20000));
        DRINK_MENU.put(5, new Drink(5, "Nước suối", 15000));
    }

    // 1) Lấy danh sách nước
    @GetMapping("/drinks")
    public List<Drink> getDrinks() {
        return new ArrayList<>(DRINK_MENU.values());
    }

    // 2) Tạo order mới
    @PostMapping("/orders")
    public ResponseEntity<CafeOrder> createOrder(@RequestBody CreateOrderRequest request) {
        if (request.getItems() == null || request.getItems().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<OrderItem> orderItems = new ArrayList<>();
        int total = 0;

        for (CreateOrderRequest.Item item : request.getItems()) {
            Drink drink = DRINK_MENU.get(item.getDrinkId());
            if (drink == null) {
                // nếu có drinkId không tồn tại thì trả 400
                return ResponseEntity.badRequest().build();
            }
            if (item.getQuantity() <= 0) {
                return ResponseEntity.badRequest().build();
            }

            OrderItem orderItem = new OrderItem(drink, item.getQuantity());
            orderItems.add(orderItem);
            total += orderItem.getLinePrice();
        }

        int orderId = NEXT_ORDER_ID++;
        CafeOrder order = new CafeOrder(
                orderId,
                request.getCustomerName(),
                orderItems,
                total,
                "NEW",
                LocalDateTime.now()
        );

        ORDERS.put(orderId, order);

        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    // 3) Lấy danh sách tất cả order
    @GetMapping("/orders")
    public List<CafeOrder> getOrders() {
        return new ArrayList<>(ORDERS.values());
    }

    // 4) Lấy chi tiết 1 order theo id
    @GetMapping("/orders/{id}")
    public ResponseEntity<CafeOrder> getOrderById(@PathVariable int id) {
        CafeOrder order = ORDERS.get(id);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(order);
    }

    // 5) Cập nhật trạng thái order: NEW -> PAID / CANCELLED
    @PutMapping("/orders/{id}/status")
    public ResponseEntity<CafeOrder> updateStatus(@PathVariable int id,
                                                  @RequestParam String status) {
        CafeOrder order = ORDERS.get(id);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        String upper = status.toUpperCase();
        if (!upper.equals("NEW") && !upper.equals("PAID") && !upper.equals("CANCELLED")) {
            return ResponseEntity.badRequest().build();
        }

        order.setStatus(upper);
        return ResponseEntity.ok(order);
    }
}
