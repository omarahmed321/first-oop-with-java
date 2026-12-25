import model.*;
import  service.*;

public class Main {
    public static void main(String[] args) {
        PrintedBook b1 = new PrintedBook("Java Notes", "Omar");
        PrintedBook b2 = new PrintedBook("Effective Java", "Robert Martin", 464);

        System.out.println(b1);
        try {
            b2.setPages(-4);

        } catch (IllegalArgumentException e) {

            System.out.println("Error:" + e.getMessage());
        }
System.out.println(b2.getPages());

b2.setPages(500);
System.out.println(b2.getPages());


PrintedBook b3 = new PrintedBook("Java Notes", "Omar");
System.out.println(b1 == b3);
System.out.println(b1.equals(b3));
Shelf<PrintedBook> s1 = new Shelf<>();
s1.add(b1);
s1.get(0).borrow();
    }
}