public class novelTest {
    
    public static void main(String[] args) {
        System.out.println("======novel======");
        novel novel1 = new novel();
        novel novel2 = new novel("laskar Pelangi", "Andrea Hirata", 80000.0, 123456789, "motivasi");

        
        novel1.display();
        System.out.println();
        novel2.display();

        //Getter and Setter application
        novel novel3 = new novel();
        novel3.setTitle("Ayat-ayat Cinta");
        novel3.setAuthor("Habiburrahman El Shirazy");
        novel3.setPrice(85000.0);
        novel3.display();

        
    }
}
