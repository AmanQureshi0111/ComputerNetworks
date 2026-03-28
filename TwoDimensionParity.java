
import java.util.Scanner;   

public class TwoDimensionParity{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n,m,i,j,b;
        System.out.println("For two dimensional even parity check:");
        System.out.println("Enter the number of rows: ");
        n=input.nextInt();
        System.out.println("Enter the number of columns: ");
        m=input.nextInt();
        input.nextLine();
        String[] arr=new String[n];
        int row[]=new int[n+1];
        int col[]=new int[m];
        for(i=0;i<n;i++){
            System.out.println("Enter row: ");
            arr[i]=input.nextLine();
        }
        // For row Parity
        for(i=0;i<n;i++){
            b=0;
            for(j=0;j<m;j++){
                if(arr[i].charAt(j)=='1'){
                    b++;
                }
            }
            if(b%2==0){
                row[i]=0;
            }else{
                row[i]=1;
            }
        }
        // For column Parity
        for(i=0;i<m;i++){
            b=0;
            for(j=0;j<n;j++){
                if(arr[j].charAt(i)=='1'){
                    b++;
                }
            }
            if(b%2==0){
                col[i]=0;
            }else{
                col[i]=1;
            }
        }
        // for the last row
        for(i=0;i<n;i++){
            b=0;
            if(row[i]=='1'){
                b++;
            }
            if(b%2==0){
                row[n]=0;
            }else{
                row[n]=1;
            }
        }
        //Printing the result
        System.out.println("Two dimensional even Parity along wiht message is:");
        for(i=0;i<n;i++){
            System.out.println(arr[i]+row[i]);

        }
        for(i=0;i<m;i++){
            System.out.print(col[i]);
        }
        System.out.print(row[n]);
    }
}