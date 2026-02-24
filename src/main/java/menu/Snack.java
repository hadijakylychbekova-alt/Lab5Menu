package menu;

public class Snack extends Menuitem{
    public Snack(String name, double price) {
        super(name, price);
    }
    @Override
    public void serve() {
        System.out.println("Snack Serve "+getName());
    }
}
