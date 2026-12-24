public abstract class  Book {
    private String title;
    private String author;
    private int pages;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;

    }

    public void printInfo() {
        System.out.println("title:" + title);
        System.out.println("author:" + author);
        System.out.println("pages:" + pages);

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