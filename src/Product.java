public class Product {
    private String name;
    private int id;
    private int price;

    public Product(int id, String name, int price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId(){
        return this.id;
    }

    public int getPrice(){
        return this.price;
    }

    public String getName(){
        return this.name;
    }

    @Override
    public String toString(){
        return id + ". " + name + " - Ksh " + price;
    }
}
