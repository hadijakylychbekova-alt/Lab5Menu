package menu;

public class MenuMain {
    public static void main(String[] args) {
        Menuitem item1 = new Coffee("Espresso",50);
        Menuitem item2 = new Snack("Croissant",250);
        item1.setPrice(50);
        item2.setPrice(250);
        item1.serve();
        item2.serve();
        Menuitem.PriceInfo price1 = item1.new PriceInfo();
        Menuitem.PriceInfo price2 = item2.new PriceInfo();
        price1.showPrice();
        price2.showPrice();
        double total = item1.getPrice()+item2.getPrice();
        System.out.println("Total Price: "+total);
    }
}
