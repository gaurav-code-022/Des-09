package Desember.array_09.book;
import java.util.Scanner;

public class Book {
    private String title;
    private String author;
    private double price;
    private Scanner sc = new Scanner(System.in);

    public Book(){
        acceptData();
        System.out.println();
        showData();
    }
    public Book(String title, String author){
        System.out.println("Title Of Book is : "+title);
        System.out.println("Author Of Book is : "+author);
    }
    public Book(String title, String author, double price){
        System.out.println("Title Of Book is : "+title);
        System.out.println("Author Of Book is : "+author);
        System.out.println("Price Of Book is : "+price);
    }

    public void setTitle(String title){
        this.title=title;
    }
    public String getTitle(){
        return title;
    }
    public void setAuthor(String author){
        this.author=author;
    }
    public String getAuthour(){
        return author;
    }
    public void setPrice(double price ){
        this.price=price;
    }
    public double getPrice(){
        return price;
    }

    public void acceptData(){
        System.out.print("Enter Title of Book : ");
        setTitle(sc.next());
        System.out.print("Enter Author of Book : ");
        setAuthor(sc.next());
        System.out.print("Enter the price of Book : ");
        setPrice(sc.nextDouble());
    }

    public void showData(){
        System.out.println("Title Of Book Is : "+getTitle());
        System.out.println("Author Of Book Is : "+getAuthour());
        System.out.println("Price Of Book Is : "+getPrice());
    }
}
