package labprogram0.bookdrive01;

class Book{
    // Instance variable
    int bookId;
    String bookName;
    String author;
    double price;
    //1.Default constructor
    Book(){
        bookId=101;
        bookName="unknown";
        author="unknown";
        price=0.0;
    }
    //2.parameterized constructor(4 parameters)
    Book(int bookId,String bookName,String author,double price){
        this.bookId=bookId;
        this.bookName=bookName;
        this.author=author;
        this.price=price;
    }
    // 3.overloaded constructor (2 parameters)
    Book(int bookId,String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not assigned";
        this.price = 0.0;
    }
    //4.overloaded constructor (3 parameters)
    Book(int bookId,String bookName,String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }
    //5.display
    void display(){
        System.out.println("Book Id:"+bookId);
        System.out.println("Book Name"+bookName);
        System.out.println("Book Author"+author);
        System.out.println("Book price"+price);
        System.out.println("--------------------------");

    }

}


public class BookDrive {
    public static void main(String[] args) {
        //1.calling default constructor
        Book b1=new Book();
        Book b2=new Book(102,"java programming","james goaling",650.50);
        Book b3=new Book(103,"python");
        Book b4=new Book(104,"c++","vinay");
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }

}