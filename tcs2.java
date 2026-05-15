import java.util.Scanner;

public class tcs2 {
    public static void main(String[] args) {
        
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        String b="";
        for(int i=a;i!=0;i=i/2)
        {
            b=i%2+b;
        }
b=b.replaceAll("1", "2");
b=b.replaceAll("0", "1");
b=b.replaceAll("2", "0");

System.out.println("jenduijnd  "+b);

    }
    
}
