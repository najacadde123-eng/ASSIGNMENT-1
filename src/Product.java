public class Product {

    // ---- Attributes

    private String id;
    private String name;
    private double price;
    private double discount;

    // ---- Constructor ----

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getter Methods

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public double priceAfterDiscount() {
        return price * (1 - discount / 100);
    }

    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        return afterDiscount * 1.05;
    }
}