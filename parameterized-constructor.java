class Book 
{
    String title;
    double price;
    Book(String t,double p) 
    {
        title=t;
        price=p;
    }
    
    void displayDetails() 
    {
        System.out.println("Title: "+title);
        System.out.println("Price: Rs "+price);
    }
    
    public static void main(String[] args) 
    {
        Book book=new Book("Java Basics",29.99);
        book.displayDetails();
    }
}