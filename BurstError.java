import java.util.Scanner;
public class BurstError extends Exception {
    public static void main(String[] args) {
        int i1=0,i2=0,f=0;
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter a sender side message: ");
            String senderMessage = input.nextLine();
            System.out.println("Enter a receiver side message: ");
            String receiverMessage=input.nextLine();
            for(int i=0;i<senderMessage.length();i++){
                if(senderMessage.charAt(i)!=receiverMessage.charAt(i)){
                    if(f==0){
                        i1=i;
                        f=1;
                    }else{
                        i2=i;   
                    }
                }
            }
        }
        if(f==0){
            System.out.println("No error in the message");
        }else{
            if(i2==0){
                System.out.println("Error is at position "+(i1+1));
            }else{
                System.out.println("There is burst error of length "+(i2-i1+1));
            }
        }
    }
}
