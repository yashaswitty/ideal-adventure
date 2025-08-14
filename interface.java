class Test 
{
    public static void main(String[] args) 
    {
        MultiTalentedPerson person=new MultiTalentedPerson();
        person.writeCode();
        person.singSong();
    }
}
interface Coder 
{
    void writeCode();
}
interface Singer 
{
    void singSong();
}
class MultiTalentedPerson implements Coder, Singer 
{
    public void writeCode() 
    {
        System.out.println("Writing Java code...");
    }
    public void singSong() 
    {
        System.out.println("Singing a beautiful song...");
    }
}
