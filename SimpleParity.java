
import java.util.Scanner;

public class SimpleParity {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter Binary message :");
            String b=input.nextLine();
            int result = 0;
            for(int i=0;i<b.length();i++){
                if(b.charAt(i)=='1'){
                    result++;
                }
            }
            if(result%2==0){
                System.out.println("Even Parity message is "+b+"0");
                System.out.println("Odd parity message is "+b+"1");
            }else{
                System.out.println("Even Parity message is "+b+"0");
                System.out.println("Odd parity message is "+b+"1");
            }
        }
    }
}
