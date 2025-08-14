import java.util.Scanner;
class MulArray
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows of Array 1: ");
        int m1=sc.nextInt();
        System.out.println("Enter the number of columns of Array 1: ");
        int n1=sc.nextInt();
        System.out.println("Enter the number of rows of Array 2: ");
        int m2=sc.nextInt();
        System.out.println("Enter the number of columns of Array 2: ");
        int n2=sc.nextInt();
        if(m1<=0 || n1<=0 || m2<=0 || n2<=0)
        {
            System.out.println("Rank of a matrix is always a positive integer.");
        }
        else if(n1!=m2)
        {
            System.out.println("Matrix multiplication is not possible. Number of columns in first matrix must equal number of rows in second matrix.");
        }
        else
        {
            double arr1[][]=new double[m1][n1];
            double arr2[][]=new double[m2][n2];
            double arr3[][]=new double[m1][n1];
            System.out.println("Enter Array 1 elements: ");
            for(int i=0;i<m1;i++)
            {
                for(int j=0;j<n1;j++)
                {
                    arr1[i][j]=sc.nextDouble();
                }
            }
            System.out.println("Enter Array 2 elements: ");
            for(int i=0;i<m2;i++)
            {
                for(int j=0;j<n2;j++)
                {
                    arr2[i][j]=sc.nextDouble();
                }
            }
            System.out.println("Array 1: ");
            for (int i=0;i<m1;i++)
            {
                for (int j=0;j<n1;j++) 
                {
                    System.out.print(arr1[i][j] + "  ");
                }
                System.out.println();
            }
            System.out.println("Array 2:");
            for (int i=0;i<m2;i++)
            {
                for (int j=0;j<n2;j++) 
                {
                    System.out.print(arr2[i][j] + "  ");
                }
                System.out.println();
            }
            for(int i=0;i<m1;i++) 
            {
                for(int j=0;j<n1;j++)
                {
                    arr3[i][j]=0;
                    for(int k=0;k<n1;k++) 
                    {
                        arr3[i][j]+=arr1[i][k]*arr2[k][j];
                    }
                }
            }
            System.out.println("Resultant matrix after multiplication:");
            for(int i=0;i<m1;i++) 
            {
                for(int j=0;j<n2;j++)
                {
                    System.out.print(arr3[i][j]+" ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}