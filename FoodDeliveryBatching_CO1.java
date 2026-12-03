import java.util.*;
class Order {
    int orderId;
    String location;
    Order(int orderId, String location) {
        this.orderId = orderId;
        this.location = location;
    }
}
public class FoodDeliveryBatching_CO1 {
    public static void main(String[] args) {
        Order[] orders = {
            new Order(101, "Ameerpet"),
            new Order(102, "Kukatpally"),
            new Order(103, "Ameerpet"),
            new Order(104, "Miyapur"),
            new Order(105, "Kukatpally"),
            new Order(106, "Ameerpet"),
            new Order(107, "Miyapur")
        };
        int maxOrders = 2;
        HashMap<String, ArrayList<ArrayList<Order>>> batches = new HashMap<>();
        for (Order order : orders) {
            String location = order.location;
            if (!batches.containsKey(location)) batches.put(location, new ArrayList<>());
            ArrayList<ArrayList<Order>> locationBatches = batches.get(location);
            if (locationBatches.isEmpty() || locationBatches.get(locationBatches.size() - 1).size() == maxOrders) locationBatches.add(new ArrayList<>());
            locationBatches.get(locationBatches.size() - 1).add(order);
        }
        int rider = 1;
        System.out.println("FOOD DELIVERY RIDER BATCHING");
        System.out.println("----------------------------");
        for (String location : batches.keySet()) {
            for (ArrayList<Order> batch : batches.get(location)) {
                System.out.println("\nRider " + rider);
                System.out.println("Location: " + location);
                for (Order order : batch) System.out.println("Order ID: " + order.orderId);
                rider++;
            }
        }
        System.out.println("\nTotal Riders Required: " + (rider - 1));
    }
}
