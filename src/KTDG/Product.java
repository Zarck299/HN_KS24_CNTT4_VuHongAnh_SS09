package KTDG;

abstract class Product{
    public String id;
    public String name;
    public double price;
    public Product(String id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public String getId(){
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public abstract void displayInfo();
}