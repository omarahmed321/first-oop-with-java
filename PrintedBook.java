public class PrintedBook extends  Book{
    public PrintedBook(String title,String author,int pages){
        super(title,author,pages);
    }
    @Override
    public String getType (){
return "Printed";
    }
}