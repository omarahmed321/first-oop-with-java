package model;
public class PrintedBook extends Book implements Borrowable {
    private boolean borrowed;

    public PrintedBook(String title, String author, int pages) {
        super(title, author, pages);
    }
    public PrintedBook(String title,String author){
      this(title,author,MIN_PAGES);
    }

    @Override
    public Booktype  getType() {
        return Booktype.PRINTED;
    }

    @Override

    public void borrow() {
        if (borrowed) {
            System.out.println(getTitle() + " is already borrowed ");
        } else {
            borrowed = true;
            System.out.println(getTitle() + " borrowed");
        }
    }

    @Override
    public void returnBook() {
        if (borrowed) {
            borrowed = false;
            System.out.println(getTitle() + " returned");
        } else {
            System.out.println("you haven't borrowed book to return.");
        }

    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }
}