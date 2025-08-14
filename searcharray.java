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
            System.out.println("Enter " + n + " elements:");
            for(int i=0;i<n;i++) 
            {
                arr[i]=sc.nextDouble();
            }
            
            System.out.println("Enter the element to search in the array: ");
            double key=sc.nextDouble();
            boolean found=false;
            for(int i=0;i<n;i++) 
            {
                if(arr[i]==key) 
                {
                    System.out.println("The element is present in the array at index "+i+".");
                    found=true;
                    break;
                }
            }
            if(!found) 
            {
                System.out.println("The element is not present in the given array.");
            }
        }
        sc.close();
    }
}