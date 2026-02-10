import java.util.Scanner;
public class Pattern 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();

        System.out.print("Enter pattern: ");
        String pat=sc.next(); 
        int count=0;

        for (int i=a;i<=b;i++) 
        {
            String num =String.valueOf(i);
            if (num.contains(pat)) 
            {
                count++;  
            }
        }
        System.out.println("The number of times \"" + pat + "\" occurred between " + a + " and " + b + " : " + count);
    }
}
