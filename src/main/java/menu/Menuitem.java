package menu;

public class Menuitem {
    private String name;
    private double price;
    public Menuitem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void serve(){
        System.out.println("serving item "+name);
    }
    class PriceInfo{
        public void showPrice(){
            System.out.println(name +" costs "+price);
        }
    }
}
