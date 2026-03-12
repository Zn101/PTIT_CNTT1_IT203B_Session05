package ra.edu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

class Product {
    private int id;
    private String name;
    private int quantity;
    private String category;

    public Product(int id, String name, int quantity, String category) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.category = category;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }
    public String getCategory() {
        return getCategory();
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        ArrayList<Product> productArrayList = new ArrayList<>();

        do {
            System.out.println("=====PRODUCT MANAGER SYSTEM=====");
            System.out.println("1. Them san pham moi");
            System.out.println("2. Hien thi danh sach san pham");
            System.out.println("3. Cap nhat so luong theo id");
            System.out.println("4. Xoa san pham da het hang");
            System.out.println("5. Thoat chuong trinh");
            System.out.println("================================");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    int id;
                    String name;
                    int quantity;
                    String category;
                    System.out.println("Nhap vao id san pham: ");
                    id = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhap vao ten san pham: ");
                    name = sc.nextLine();
                    System.out.println("Nhap vao so luong san pham: ");
                    quantity = Integer.parseInt(sc.nextLine());
                    System.out.println("Nhap vao danh much san pham: ");
                    category = sc.nextLine();

                    Product product = new Product(id, name, quantity, category);
                    productArrayList.add(product);
                    break;
                case 2:
                    productArrayList.stream();
                    break;
                case 3:
                    int idToUpdate;
                    System.out.println("Nhap vao id san pham can update");
                    idToUpdate = Integer.parseInt(sc.nextLine());
                    break;
                case 4:
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Lua chon khong hop le");
            }
        } while (choice != 5);
    }
}
