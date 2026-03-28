import java.util.Scanner;

public class HammingDistance {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter the first binary number code: ");
            String a=input.nextLine();
            System.out.println("Enter the second binary number code: ");
            String b=input.nextLine();
            int count = hammingDistance(a, b);
            System.out.println("The Hamming distance between the two binary numbers is: "+count);
        }
    }
    static int hammingDistance(String s1,String s2){
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}
