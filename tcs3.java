import java.util.Scanner;

public class tcs3 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        // String day=scan.next();
        // int n=scan.nextInt();
        
        // String[] week={"mon","tue","wed","thur","fri","sat","sun"};
        // int i;
        // for(i=0;i<7;i++)
        // {
        //     if(week[i].equals(day))
        //         break;
        // }

        // int res=1;
        // n=n-(6-i);

        // if(n>0)
        // {
        //     res=res+n/7;
        // }
        // System.out.println(res);

        String day=scan.next();
        int n=scan.nextInt();
        String[] week={"mon","tue","wed","thur","fri","sat","sun"};
int i;
        for(i=0;i<7;i++)
        {
            if(week[i].equals(day));
            break;
        }

        int res=1;
        n=n-(6-i);

        if(n>0)
        {
            res=res+n/7;
        }
        System.out.println(res);
    }
}
