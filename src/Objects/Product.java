package Objects;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString(){
        return "ID: " + id +
                " | Name: " + name +
                " | Price: $" + price +
                " | Qty: " + quantity;
    }

}
