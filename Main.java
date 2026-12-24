public class Main {
    public static void main(String[] args) {
        PrintedBook b1 = new PrintedBook("Clean Code", "Robert Martin", 464);
        PrintedBook b2 = new PrintedBook("Effective Java", "Robert Martin", 464);

        b1.borrow();
        b1.borrow();
        b2.borrow();
       b1.returnBook();
       System.out.println(b1.isBorrowed());
    }
}