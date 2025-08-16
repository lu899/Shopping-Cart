import java.util.*;

public class App {
    public static shoppingCart cart = new shoppingCart();
    private static Scanner scanner = new Scanner(System.in);
    public ArrayList<Product> ourProducts = new ArrayList<>();
    public static void main(String[] args) throws Exception {
        System.out.println("**********************************");
        System.out.println("Welcome to Happy Mart Supermarket!");
        System.out.println("**********************************");

        boolean isrunning = true;
        int choice;
        App app = new App();
        app.createProducts();

        while (isrunning) {
            System.out.println();
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Item");
            System.out.println("5. Checkout");
            System.out.println("6. View GUI version");
            System.out.println("7. Exit");

            System.out.print("Enter your Choice: ");
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1 -> app.viewProducts();
                case 2 -> app.addToCart();
                case 3 -> cart.viewCart();
                case 4 -> app.removeItem();
                case 5 -> app.checkOut();
                case 7 -> isrunning = false;
                case 6 -> new gui().go();    
                default -> System.out.println("Invalid choice!!");
            }
        }

        scanner.close();
    }

    public void createProducts(){
        Product product1 = new Product(1, "Tomato", 30, "src\\Images\\tomato-removebg-preview.png");
        Product product2 = new Product(2, "Shampoo", 150, "src\\Images\\shampoo.jpeg");
        Product product3 = new Product(3, "NoteBook", 300, "src\\Images\\n" + //
                        "otebook.jpeg");
        Product product4 = new Product(4, "Milk", 80, "src\\Images\\milk-removebg-preview.png");
        Product product5 = new Product(5, "Sugar", 120, "src\\Images\\sugar-removebg-preview.png"); 
        Product product6 = new Product(6, "Tea Leaves", 65, "src\\Images\\tea leaves.png");
        Product product7 = new Product(7, "Pen", 20, "src\\Images\\pen.jpeg");
        Product product8 = new Product(8, "fruits", 100, "src\\Images\\fruits.jpeg");
        Product product9 = new Product(9, "Coca cola", 140, "src\\Images\\Coke-removebg-preview.png");
        Product product10 = new Product(10, "Lotion", 400, "src\\Images\\lotion-removebg-preview.png");

        ourProducts.add(product1);
        ourProducts.add(product2);
        ourProducts.add(product3);
        ourProducts.add(product4);
        ourProducts.add(product5);
        ourProducts.add(product6);
        ourProducts.add(product7);
        ourProducts.add(product8);
        ourProducts.add(product9);
        ourProducts.add(product10);
    }

    public void viewProducts(){
        for (Product product : ourProducts) {
            System.out.println(product.toString());
        }
    }

    public void addToCart(){
        System.out.print("Enter product id: ");
        int id = scanner.nextInt();
        System.out.print("Enter the quantity: ");
        int quantity = scanner.nextInt();
        Product product = ourProducts.remove(id-1);
        System.out.println(product.toString());
        cart.addToCart(product, quantity);
    }

    public void removeItem(){
        System.out.print("Enter product Id: ");
        int id = scanner.nextInt();
        cart.removeFromCart(id);
    }

    public void checkOut(){
        int total = cart.calculateTotal();
        System.out.print("Cash Please: ");
        int cash = scanner.nextInt();
        int balance;
        if (cash >= total) {
            balance = cash - total;
            System.out.println("Thank you for shopping at Happy Mart!!");
            System.out.println("Here is your change: " + balance);
        } else {
            System.out.println("Sorry not enought cash!! Security!!");
        }
        cart.clearCart();
    }
}
