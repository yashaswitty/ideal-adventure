class Box 
{
    double length;
    double width;
    double height;
    Box() 
    {
        length=1.0;
        width=1.0;
        height=1.0;
    }
    Box(double size) 
    {
        length=size;
        width=size;
        height=size;
    }
    Box(double l,double w,double h) 
    {
        length=l;
        width=w;
        height=h;
    }
    double calculateVolume() 
    {
        return length*width*height;
    }    public static void main(String[] args) 
    {
        Box box1=new Box();
        Box box2=new Box(2.0);
        Box box3=new Box(3.0, 4.0, 5.0);
        System.out.println("Volume of Box1: "+box1.calculateVolume());
        System.out.println("Volume of Box2: "+box2.calculateVolume());
        System.out.println("Volume of Box3: "+box3.calculateVolume());
    }
}