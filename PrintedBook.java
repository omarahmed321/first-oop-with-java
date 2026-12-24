public class PrintedBook extends  Book implements Borrowable{
    private boolean borrowed; 
    public PrintedBook(String title,String author,int pages){
        super(title,author,pages);
    }
    @Override
    public String getType (){
return "Printed";
    }

    @Override 
    
    public void borrow(){
if(borrowed){
    System.out.println(getTitle()+" is already borrowed ");
}
else{
    borrowed=true;
    System.out.println(getTitle()+" borrowed");
}
    };
@Override 
    public void returnBook(){
        borrowed=false;
        System.out.println(getTitle()+" returned");
    };
@Override 
    public boolean isBorrowed(){
        return borrowed;
    };
}