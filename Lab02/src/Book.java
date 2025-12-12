public class Book {
    String title; // primitive type
    String author;
    double price;
    double discount;

    public Book() {
        this("Unkown","Unkown",1.0,0); //ใช้แทน 3 บันทัดด้านล่างได้
//        this.title = "Unknown";
//        this.author = "Unknown";
//        this.price = 1.0;
    }
//    สร้าง construct ใน level เดียวกัน
    public Book(String title, String author, double price, double discount) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.discount = discount;
    }


    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void applyDiscount(double newDiscount){
        this.discount = newDiscount;
        if(discount < 0 || discount > 100){
            System.out.println("Error");
            newDiscount = 0;
        }
        else {
            this.price = price - (price * (discount / 100));
        }
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        if(discount >= 0 && discount <= 100){
            System.out.println("Discount: " + discount + "%");
        }
        else {
            System.out.println("Discount Error: "+ discount + " is out of Range");
        }
        System.out.println(" ");
    }

}
