import java.util.Scanner;

public class Checksum {
   static String badd(String s1, String s2){
    char s='0', c='0';
    String t="";
    for(int j=7;j>=0;j--){
        if(s1.charAt(j)=='0'&&s2.charAt(j)=='0'){
            if(c=='0'){
                s='0';
                c='0';
            }else{
                s='1';
                c='0';
            }
        }else if(s1.charAt(j)=='0'&&s2.charAt(j)=='1'){
            if(c=='0'){
                s='1';
                c='0';
            }else{
                s='0';
                c='1';
            }
        }
        else if(s1.charAt(j)=='1'&&s2.charAt(j)=='0'){
            if(c=='0'){
                s='1';
                c='0';
            }else{
                s='0';
                c='1';
            }
        }else if(s1.charAt(j)=='1'&&s2.charAt(j)=='1'){
            if(c=='0'){
                s='0';
                c='1';
            }else{
                s='1';
                c='1';
            }
        }
        if(s=='0'){
            t='0'+t;
        }else{
            t='1'+t;
        }
    }
    if(c=='1'){
        t=badd(t, "00000001");
    }
    return t;
    }
    public static void main(String[] args)
    {
        int i;
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter number of 8 bit parts: ");
        int n=cin.nextInt();
        cin.nextLine();
        String arr[]=new String[n];
        for(i=0;i<n;i++)
        {
            System.out.println("Enter part: ");
            arr[i]=cin.nextLine();
        }
        String checksum=arr[0];
        for(i=1;i<n;i++)
        {
            checksum=badd(checksum, arr[i]); 
        }
        String ccs="";
        for(i=0;i<8;i++)
        {
            if(checksum.charAt(i)=='0')
            ccs=ccs+'1';
            else
            ccs=ccs+'0';
        }
        System.out.println("Value of checksum is: "+ccs);
    }
}
