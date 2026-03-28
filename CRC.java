
import java.util.Scanner;

public class CRC {
    public static void main(String[] args) {
        try (Scanner cin = new Scanner(System.in)) {
            String messsage, divisor, omsg="";
            int n,l,i,j;
            System.out.println("Enter message: ");
            messsage=cin.nextLine();
            System.out.println("Enter divisor: ");
            divisor=cin.nextLine();
            omsg=omsg+messsage;
            n=messsage.length();
            l=divisor.length();
            for(i=1;i<l;i++)
            {
                messsage=messsage+"0";
            }
            System.out.println("Message appended with 0s: ");
            System.out.println(messsage);
            char t[]=new char[l];
            for(i=0;i<l;i++)
            {
                if(messsage.charAt(i)==divisor.charAt(i))
                    t[i]='0';
                else
                    t[i]='1';
            }
            for(j=l;j<messsage.length();j++)
            {
                for(i=0;i<l-1;i++)
                {
                    t[i]=t[i+1];
                }
                t[l-1]=messsage.charAt(j);
                if(t[0]=='0')
                    continue;
                for(i=0;i<l;i++)
                {
                    if(t[i]==divisor.charAt(i))
                        t[i]='0';
                    else
                        t[i]='1';
                }
            }
            System.out.println("Remainder obtained is: ");
            for(i=0;i<l;i++)
                System.out.print(t[i]);
            System.out.println();
            for(i=1;i<l;i++)
            {
                omsg=omsg+t[i];
            }
            System.out.println("Message with CRC is: ");
            System.out.println(omsg);

        }
    }
}
