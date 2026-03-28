
import java.util.HashMap;
import java.util.Scanner;

public class BlockCoding {
    public static void main(String[] args) {
        HashMap<String,String> map1=new HashMap<>();
        map1.put("00", "000");
        map1.put("01","011");
        map1.put("10","101");
        map1.put("11","110");
        HashMap<String,String> map2=new HashMap<>();
        map2.put("000","00"); 
        map2.put("011","01");
        map2.put("101","10");
        map2.put("110","11");
        String sender, receiver;
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter the sender's number:");
            sender=input.nextLine();
            System.out.println("Coded message for given input is "+map1.get(sender));
            System.out.println("Enter Coded message received :");
            receiver=input.nextLine();
        }
        if(map2.containsKey(receiver)){
            System.out.println("Decoded message for given input is "+map2.get(receiver));
        }else{
            System.out.println("Received code word is discarded");
        }
    }
}
