import static java.lang.Double.min;
import java.util.Scanner;
public class minimumHammingDistance {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter number of Codes: ");
            int n=input.nextInt();
            String codes[]=new String[n];
            for(int i=0;i<n;i++){
                System.out.println("Enter Code "+(i+1)+": ");
                codes[i]=input.next();
            }
            int minHammingDistance=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                for(int j=i+1;j<n;j++){
                    minHammingDistance=(int) min(minHammingDistance,hammingDistance(codes[i],codes[j]));
                }
            }
            System.out.println("Minimum Hamming Distance between codes is "+minHammingDistance);
        }
    }
    static int hammingDistance(String s1,String s2){
        int count=0;
        for(int i=0;i<s1.length();i++){
            if(s1.charAt(i)!=s2.charAt(i)){
                count++;
            }
        }
        return count;
    }
}
