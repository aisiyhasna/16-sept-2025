public class novel {
    
    private String title;
    private String author;
    private Double price;
    private int ISBN;
    private String genre;

    //Default Constructor
    public novel() {
        
        title = "laskar pelangi";
        author = "Andrea Hirata";
        price = 80000.0;
        ISBN = 123456789;
        genre = "motivasi";
    }

    //Constructor parameter
    public novel(String t, String a, Double p, int i, String string) {
        title = t;
        author = a;
        price  = p;
        ISBN = 987654321;
        genre = "fiksi";
    
    }

    //Getter
    public String getTitle() {
        return title;
    }   
    public String getAuthor() {
        return author;
    }
    public Double getPrice() {
        return price;
    }
    public int getISBN() {
        return ISBN;
    }
    public String getGenre() {
        return genre;
    }

    //setter
    public void setTitle(String t) {
        title = t;
    }
    public void setAuthor(String a) {
        author = a;
    }
    public void setPrice(Double p) {
        price = p;
    }   
    public void setISBN(int i) {
        ISBN = i;
    } 
    public void setGenre(String g) {
        genre = g;
    }
    public void display(){
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : " + price);
        System.out.println("ISBN  : " + ISBN);
        System.out.println("Genre : " + genre);
    }
}
