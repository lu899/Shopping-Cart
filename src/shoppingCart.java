import java.util.*;

public class shoppingCart {
    public ArrayList<cartItem> cartItems = new ArrayList<>();
    private int total = 0;
    private Scanner scanner = new Scanner(System.in);

    public void addToCart(Product product, int quantity){
        for(cartItem item : cartItems){
            if(item.getItem().getId() == product.getId()){
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItem newItem = new cartItem(product, quantity);
        cartItems.add(newItem);
    }

    public void removeFromCart(int productId){
        Iterator<cartItem> iterator = cartItems.iterator();
        while (iterator.hasNext()) {
            cartItem cartItem = iterator.next();
            Product product = cartItem.getItem();
            if (product.getId() == productId) {
                if (cartItem.getQuantity() > 1) {
                    System.out.println("There are " + cartItem.getQuantity() + " in the cart.");
                    System.out.print("How many do you want to remove: ");
                    int amount = scanner.nextInt();
                    if (amount >= cartItem.getQuantity()) {
                        iterator.remove();
                    } else if (amount > 0) {
                        cartItem.setQuantity(cartItem.getQuantity() - amount);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                } else {
                    iterator.remove();
                }
                System.out.println(product.getName() + " removed successfully!!");
                break;
            }
        }
    }

    public void viewCart(){
        for (cartItem cartItem : cartItems) {
            Product product = cartItem.getItem();
            System.out.println(product.toString() + " -> Quantity: " + cartItem.getQuantity());
        }
    }

    public int calculateTotal(){
        total = 0;
        for (cartItem cartItem : cartItems) {
            total += cartItem.getSubTotal();
        }
        return total;
    }

    public void clearCart(){
        cartItems.clear();
    }
}
