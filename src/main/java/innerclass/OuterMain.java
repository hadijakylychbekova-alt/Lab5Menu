package innerclass;

public class OuterMain {
    public static void main(String[] args) {
    Outerclass object = new Outerclass();
    Outerclass.InnerClass innerObject = object.new InnerClass();
    System.out.println(object.x*innerObject.y);
    }
}
