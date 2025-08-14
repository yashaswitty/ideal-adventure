class Test
{
    public static void main(String[] args) 
    {
        Child obj=new Child();
        System.out.println("Parent name: "+obj.name);
        obj.displayParentMessage();
        System.out.println("Child name: "+obj.childName);
        obj.displayChildMessage();
    }
}
class Parent 
{
    String name="Parent Class";
    void displayParentMessage() 
    {
        System.out.println("This is the Parent class method.");
    }
}
class Child extends Parent 
{
    String childName="Child Class";
    void displayChildMessage() 
    {
        System.out.println("This is the Child class method.");
    }
}

