class Product {

    private int id;
    private String name;
    private double originalPrice;

    // Constructor
    Product(int id, String name, double originalPrice) {
        this.id = id;
        this.name = name;
        this.originalPrice = originalPrice;
    }

    // Method to calculate discounted price
    public void applyOffer(double discountRate) {
        if (discountRate > 0 && discountRate <= 100) {
            double discount = originalPrice * discountRate / 100;
            originalPrice -= discount;
        }
    }

    // Method to show product details
    public void showProduct() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Price After Discount: " + originalPrice);
    }

    public static void main(String[] args) {

        Product prod = new Product(701, "Smartphone", 35000);

        System.out.println("Before Discount:");
        prod.showProduct();

        prod.applyOffer(15);   // 15% discount

        System.out.println("\nAfter 15% Discount:");
        prod.showProduct();
    }
}

