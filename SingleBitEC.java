
import java.util.Scanner;

public class SingleBitEC {
    /**
     * @param args
     */
    public static void main(String[] args) {
        
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter sender side binary message: ");
            String s=input.nextLine();
            System.out.println("Enter receiver side binary message: ");
            String r=input.nextLine();
            int f=1;
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)!=r.charAt(i)){
                    System.out.println("Error found at bit "+(i+1));
                    f=0;
                    break;
                }
            }
            if(f==1){
                System.out.println("No error found");
            }else{
                System.out.println("Error found. Correct message is "+s);
            }
        }
    }
}
