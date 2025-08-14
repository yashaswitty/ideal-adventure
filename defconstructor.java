class Rectangle 
{
    double length;
    double width;
    Rectangle() 
    {
        length=5.0;
        width=3.0;
    }
    double calculateArea() 
    {
        return length*width;
    }
    public static void main(String[] args) 
    {
        Rectangle rectangle=new Rectangle();
        System.out.println("Area of Rectangle: "+rectangle.calculateArea());
    }
}