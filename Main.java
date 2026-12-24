public class Main {
    public static void main(String[] args) {
Book b1= new Book("Clean Code","Robert Martin",464);
b1.getPages();
b1.getTitle();
b1.getClass();
Book b2= new Book("Clean Code","Robert Martin",464);
Ebook eb1 = new Ebook("java basics","omar",120 ,2.5);
Library l1 = new Library();
l1.addBook(b1);
l1.addBook(b2);
l1.addBook(eb1);
l1.printAllBooks();

    }
}