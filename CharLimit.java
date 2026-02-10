import java.util.Scanner;

public class CharLimit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        System.out.print("Enter n: ");
        int lim = sc.nextInt();

        for (int i=0;i<str.length();i++) {
            char ch = str.charAt(i);
            int count = 1;
            int flag=0;

            for (int k=0;k<i;k++) 
            {
                if (str.charAt(k)==ch) 
                {
                    flag=1;
                    break;
                }
            }

            if (flag==1) 
            {
                for (int j=0; j < str.length();j++) 
                {
                    if (str.charAt(j) == ch) {
                        count++;
                    }
                }
                if (count>lim) 
                {
                    System.out.print(ch + " ");
                    count=-999;
                    break;
                } 
            }
        }
    }
}
