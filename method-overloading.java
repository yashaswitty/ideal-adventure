class Calculator 
{
    int a=2;
    int b=3;
    int add() 
    {
        return a+b;
    }
    int add(int x, int y, int z) 
    {
        return x+y+z;
    }
    double add(double p,double q) 
    {
        return p+q;
    }
}
class Main
{
    public static void main(String[] args) 
    {
        Calculator calc=new Calculator();
        System.out.println("Sum of 2 integers: "+calc.add());
        System.out.println("Sum of 3 integers: "+calc.add(10, 20, 30));
        System.out.println("Sum of 2 doubles: "+calc.add(5.5, 4.5));
    }
}
