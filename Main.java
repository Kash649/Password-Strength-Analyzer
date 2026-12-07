import java.util.Scanner;
import java.util.UUID;

public class Main
{
    public static void main(String[] args)
    {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enther the password:- ");
        String pass = sc.nextLine();

        int score = 0;


        if (pass.length() >= 15);
        {
            score++;
        }

        if (pass.matches(".*[A-Z].*")) 
            {
            //used the regex here//
            score++;
            }

        if (pass.matches(".*[a-z].*")) 
            {
            //used the regex here//
            score++;
            }
            
        if (pass.matches(".*[0-9].*")) 
            {
            //used the regex here//
            score++;
            }
            
            

            if(pass.length() < 8 || score < 2)
            {
                System.out.println("weak password..");
                String suggested = UUID.randomUUID().toString() + "A@1";
                System.out.println("Suggested password: " + suggested);
                System.out.println("as your password was least secured");
            }
            else if (score < 4 || pass.length() < 15)
            {
                System.out.println("password is moderate..");
                String suggested = UUID.randomUUID().toString() + "A@1";
                System.out.println("Suggested password: " + suggested);
                System.out.println("as your password was moderate");
            }
            else
            {
                System.out.println("password is strong..");
            }

            sc.close();
            
    }
}
