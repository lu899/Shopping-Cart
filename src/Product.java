public class Product {
    private String name;
    private String imgUrl;
    private int id;
    private int price;

    public Product(int id, String name, int price, String imgUrl){
        this.id = id;
        this.name = name;
        this.price = price;
        this.imgUrl = imgUrl;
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

    public String getUrl(){
        return this.imgUrl;
    }

    @Override
    public String toString(){
        return id + ". " + name + " - Ksh " + price;
    }
}
