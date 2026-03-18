package KTDG;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();
        while (true) {
            System.out.println("\n---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("---------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("1. Physical Product");
                    System.out.println("2. Digital Product");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    if (type == 1) {

                        System.out.print("Weight: ");
                        double weight = sc.nextDouble();

                        Product p = ProductFactory.createProduct(type, id, name, price, weight);
                        db.addProduct(p);
                    }

                    else if (type == 2) {

                        System.out.print("Size MB: ");
                        double size = sc.nextDouble();

                        Product p = ProductFactory.createProduct(type, id, name, price, size);
                        db.addProduct(p);
                    }

                    break;

                case 2:

                    List<Product> list = db.getAllProducts();

                    if (list.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    }
                    else {
                        for (Product p : list) {
                            p.displayInfo();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Nhập ID cần cập nhật: ");
                    String updateId = sc.nextLine();

                    System.out.print("Tên mới: ");
                    String newName = sc.nextLine();

                    System.out.print("Giá mới: ");
                    double newPrice = sc.nextDouble();

                    db.updateProduct(updateId, newName, newPrice);

                    break;

                case 4:

                    System.out.print("Nhập ID cần xóa: ");
                    String deleteId = sc.nextLine();

                    db.deleteProduct(deleteId);

                    break;

                case 5:
                    System.out.println("Thoát chương trình");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}