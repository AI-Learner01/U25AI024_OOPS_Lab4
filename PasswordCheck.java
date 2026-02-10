public class PasswordCheck {

    public static int Check(String password) {
        int len = password.length();
        if (len < 5 || len > 12) {
            return 0;
        }

        int lowerCount = 0;
        int digitCount = 0;

        for (int i=0;i<len;i++) 
        {
            char ch =password.charAt(i);

            if (ch>='A' && ch<='Z') {
                return 0;   
            }

            if (!((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9'))) {
                return 0;  
            }

            if (ch >= 'a' && ch <= 'z') {
                lowerCount++;
            }

            if (ch >= '0' && ch <= '9') {
                digitCount++;
            }
        }

        if (lowerCount == 0 || digitCount == 0) {
            return 0;
        }

    
        for (int p = 1; p <= len / 2; p++) {
            for (int i = 0; i + 2 * p <= len; i++) {

                int match = 1;
                for (int j = 0; j < p; j++) {
                    if (password.charAt(i + j) != password.charAt(i + p + j)) 
                        {
                        match = 0;
                        break;
                    }
                }
                if (match == 1) 
                {
                    return 0;   
                }
            }
        }

        return 1;   
    }


    public static void main(String[] args) {
        String[] pw = {"abcanan1","abc11se","123sd123","adfasdsdf","Aasdfasd12","abc1de"};
        for (int i = 0; i < pw.length; i++) {
            System.out.println(pw[i] + " : " + Check(pw[i]));
        }
    }
}
