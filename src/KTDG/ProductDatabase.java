package KTDG;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;
    private ProductDatabase(){
        products = new ArrayList<>();
    }
    public static ProductDatabase getInstance(){
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }
    public void addProduct(Product p){
        products.add(p);
        System.out.println("New product added!");
    }
    public List<Product> getAllProducts() {
        return products;
    }
    public void updateProduct(String id, String newName, double newPrice){
        for (Product p: products){
            if (p.getId().equals(id)){
                p.setName(newName);
                p.setPrice(newPrice);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Khong tim thay san pham");
    }
    public void deleteProduct(String id) {

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {

            Product p = iterator.next();

            if (p.getId().equals(id)) {
                iterator.remove();
                System.out.println("Xóa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy sản phẩm!");
    }
}
