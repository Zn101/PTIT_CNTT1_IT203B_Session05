package ra.edu;

import java.util.*;
import java.util.stream.*;

public class ThucHanh {

    // ===== ABSTRACT CLASS =====
    static abstract class MenuItem {
        private String id;
        private String name;
        private double price;

        public MenuItem(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public abstract double calculatePrice();

        public void display() {
            System.out.println(id + " - " + name + " - " + price);
        }
    }

    // ===== FOOD =====
    static class Food extends MenuItem {

        public Food(String id, String name, double price) {
            super(id, name, price);
        }

        @Override
        public double calculatePrice() {
            return getPrice();
        }
    }

    // ===== DRINK =====
    static class Drink extends MenuItem {

        private String size;

        public Drink(String id, String name, double price, String size) {
            super(id, name, price);
            this.size = size;
        }

        @Override
        public double calculatePrice() {

            if(size.equals("L")) return getPrice() + 10000;
            if(size.equals("M")) return getPrice() + 5000;

            return getPrice();
        }
    }

    // ===== ORDER STATUS =====
    enum OrderStatus {
        PENDING, PAID, CANCELLED
    }

    // ===== ORDER =====
    static class Order {

        private String id;
        private Map<MenuItem, Integer> items = new HashMap<>();
        private OrderStatus status = OrderStatus.PENDING;

        public Order(String id) {
            this.id = id;
        }

        public void addItem(MenuItem item, int qty) {
            items.put(item, items.getOrDefault(item,0) + qty);
        }

        public double calculateTotal() {

            return items.entrySet()
                    .stream()
                    .mapToDouble(e -> e.getKey().calculatePrice() * e.getValue())
                    .sum();
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public OrderStatus getStatus() {
            return status;
        }
    }

    // ===== MENU SERVICE =====
    static class MenuService {

        private List<MenuItem> menu = new ArrayList<>();

        public void addItem(MenuItem item) {
            menu.add(item);
        }

        public void displayMenu() {
            menu.forEach(MenuItem::display);
        }

        public List<MenuItem> searchByName(String name){

            return menu.stream()
                    .filter(m -> m.getName().toLowerCase().contains(name.toLowerCase()))
                    .toList();
        }

        public List<MenuItem> searchByPrice(double min,double max){

            return menu.stream()
                    .filter(m -> m.getPrice() >= min && m.getPrice() <= max)
                    .toList();
        }

        public List<MenuItem> getMenu(){
            return menu;
        }
    }

    // ===== ORDER SERVICE =====
    static class OrderService {

        private List<Order> orders = new ArrayList<>();

        public void addOrder(Order order){
            orders.add(order);
        }

        public double calculateRevenue(){

            return orders.stream()
                    .filter(o -> o.getStatus() == OrderStatus.PAID)
                    .mapToDouble(Order::calculateTotal)
                    .sum();
        }
    }

    // ===== MAIN MENU =====
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();

        // sample menu
        menuService.addItem(new Food("F1","Burger",50000));
        menuService.addItem(new Food("F2","Pizza",80000));
        menuService.addItem(new Drink("D1","Coca",20000,"M"));
        menuService.addItem(new Drink("D2","Pepsi",20000,"L"));

        while(true){

            System.out.println("\n=== FAST FOOD SYSTEM ===");
            System.out.println("1. Show menu");
            System.out.println("2. Create order");
            System.out.println("3. Revenue");
            System.out.println("4. Search food");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    menuService.displayMenu();
                    break;

                case 2:

                    Order order = new Order(UUID.randomUUID().toString());

                    menuService.getMenu().forEach(item -> order.addItem(item,1));

                    System.out.println("Total: " + order.calculateTotal());

                    order.setStatus(OrderStatus.PAID);

                    orderService.addOrder(order);

                    break;

                case 3:

                    System.out.println("Revenue: " + orderService.calculateRevenue());

                    break;

                case 4:

                    sc.nextLine();
                    System.out.println("Enter name:");
                    String name = sc.nextLine();

                    menuService.searchByName(name)
                            .forEach(MenuItem::display);

                    break;

                case 0:
                    return;
            }
        }
    }
}