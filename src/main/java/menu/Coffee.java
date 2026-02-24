package menu;

public class Coffee extends Menuitem{
    public Coffee(String name, double price) {
        super(name, price);
    }

    @Override
    public void serve() {
        System.out.println("Coffee is serving " +getName());
    }
}
