import java.util.Scanner;

public class PerfectString 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string :");
        String str = sc.nextLine();
        int flag = 0;   

        for (int i=0;i<str.length();i++) 
        {
            char ch =str.charAt(i);
            int count= 0;

            for (int j=0;j<str.length();j++) 
            {
                if (str.charAt(j) == ch) 
                {
                    count++;
                }
            }

            if (count>1) 
            {
                flag=1;
                break;
            }
        }

        if (flag==0) 
        {
            System.out.println("Perfect String");
        } 
        else 
        {
            System.out.println("Not a Perfect String");
        }
    }
}
