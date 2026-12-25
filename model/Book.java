package model;
public abstract class  Book {
    private String title;
    private String author;
    private int pages;
public static final int MIN_PAGES = 1;
    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;

    }


    public void printInfo() {
        System.out.println("type:" + getType());
        System.out.println("title:" + title);
        System.out.println("author:" + author);
        System.out.println("pages:" + pages);
        System.out.println("minpages:"+MIN_PAGES);

    }

    public String getTitle() {
return title;
    }
    public int getPages (){
        return pages;
    }
        public abstract Booktype getType();
        public void setPages(int pages){

            if(pages <MIN_PAGES){    
                 throw new IllegalArgumentException("pages must be at least "+MIN_PAGES);}
            else{
               this.pages=pages;
            }
        
        }
@Override 
public String toString(){
    return "title:"+title +"| pages:"+pages+"| author:"+author;
}

@Override 
public boolean equals(Object other){
if(! (other instanceof Book)){
    return false;
}
  Book book = (Book) other; 
return this.title.equals(book.title) && this.author.equals(book.author);

}


    }