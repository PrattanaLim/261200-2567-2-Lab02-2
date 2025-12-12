public class Main {
    public static void main(String[] args){
        //Book book1; แค่การสร้าง object
//       Book book1 = new Book("Harry Potter","JK.Rolling",1500);
//        book1.displayDetails();
////        book1.price = 5000000; // ขีดแดงยังไม่มี new เลย
////        System.out.println(book1.title);
////        System.out.println(book1.author);
////        System.out.println(book1.price);
//        book1.updatePrice(750);
//        book1.displayDetails();
        Book unknownBook = new Book();
        unknownBook.displayDetails();

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00,0);
        hp1Book.displayDetails();

        hp1Book.updatePrice(32000.00);
        hp1Book.displayDetails();

        hp1Book.applyDiscount(50);
        hp1Book.displayDetails();

        hp1Book.applyDiscount(150);
        hp1Book.displayDetails();

        hp1Book.applyDiscount(-20);
        hp1Book.displayDetails();

    }
}
