public abstract class  Book {
    private String title;
    private String author;
    private int pages;
public final int PAGES =1;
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
        System.out.println("minpages:"+PAGES);

    }

    public String getTitle() {
return title;
    }
    public int getPages (){
        return pages;
    }
        public abstract String getType();
        public void setPages(int pages){
            this.pages=pages;
        }
}