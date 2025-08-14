import java.util.Scanner;
class SearchArray 
{
    public static void main(String args[]) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        if (n<=0) 
        {
            System.out.println("Array size should be a positive integer.");
        } 
        else 
        {
            double[] arr=new double[n];
            System.out.println("Enter "+n+" elements:");
            for(int i=0;i<n;i++) 
            {
                arr[i]=sc.nextDouble();
            }
            double sum=0;
            for(int i=0;i<n;i++)
            {
                sum=arr[i]+sum;
            }
            double avg=sum/n;
            System.out.println("The average of the array elements is: "+avg);
            sc.close();
        }
    }
}