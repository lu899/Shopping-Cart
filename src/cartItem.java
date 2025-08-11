public class cartItem {
    private Product item;
    private int quantity;

    public cartItem(Product item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    public Product getItem(){
        return this.item;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public void setQuantity(int amount){
        this.quantity -= amount;
    }

    public int getSubTotal(){
        return this.quantity * this.item.getPrice();
    }
}
