class Product {
    private int productId;

    public Product(int productId) {
        this.productId = productId;
    }

    public void showDetails() {
        System.out.println("Product ID: " + productId);
    }
}

class Electronics extends Product {
    private String warranty;

    public Electronics(int productId, String warranty) {
        super(productId); // Call the parent class constructor
        this.warranty = warranty;
    }

    @Override
    public void showDetails() {
        super.showDetails(); // Call the parent class's showDetails()
        System.out.println("Warranty: " + warranty);
    }
}

public class Main {
    public static void main(String[] args) {
        Electronics laptop = new Electronics(101, "2 years");
        laptop.showDetails();
    }
}