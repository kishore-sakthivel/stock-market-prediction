import java.util.Scanner;
import java.util.*;
import java.util.Arrays;

class tcss
{
    public static void main(String []args)
    {
        Scanner scan=new Scanner(System.in);
	System.out.println("enter how many nos.");
	int n=scan.nextInt();
	int[] arr=new int[n];
    int count=0;
    for(int i=0;i<n;i++)
    {
        arr[i]=scan.nextInt();
    }

    for(int i=0;i<n;i++)
    {
        if(arr[i]!=0)
        {
            
            arr[count++]=arr[i];
        }
    }

   
    for(int ii=count;ii<n;ii++)
    {
        arr[ii]=0;
    }

    System.out.println("vbasxhbsxdjbsd");
        for(int i=0;i<n;i++)
    {
        System.out.println(arr[i]);
    }
    }
}