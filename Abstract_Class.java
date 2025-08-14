class Abstract_Class
{
    public static void main(String[] args)
    {
        Dog dog=new Dog();
        dog.eat();
        dog.makeSound();
        Cat cat=new Cat();
        cat.eat();
        cat.makeSound();
    }
}
abstract class Animal
{
    public void eat()
    {
        System.out.println("This animal eats food.");
    }
    abstract void makeSound();
}
class Dog extends Animal
{
    void makeSound()
    {
        System.out.println("Dog barks: Woof!");
    }
}
class Cat extends Animal
{
    void makeSound()
    {
        System.out.println("Cat meows: Meow!");
    }
}
