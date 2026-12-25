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
    }
}