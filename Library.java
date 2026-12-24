import java.util.ArrayList;
public class Library{

    private ArrayList <Book>books;
    public Library(){
        books= new ArrayList<>();
    }
    public void addBook(Book book){
books.add(book);
    }
    
    public void printAllBooks(){
        for(int i =0 ; i< books.size();i++){
            System.out.println("book"+(i+1)+":");
            System.out.println("type:"+books.get(i).getType());
            books.get(i).printInfo();
        }
    }
}