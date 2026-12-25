package model;
public class Ebook extends Book{
    private double fileSize;
    public Ebook(String title,String author,int pages,double fileSize){
        super(title,author,pages);
        this.fileSize=fileSize;
    }
    @Override
public   void printInfo() {
    super.printInfo();
    System.out.println("filesize:"+fileSize);
}
@Override  
public Booktype getType(){
    return Booktype.EBOOK;
}
}