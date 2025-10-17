import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int t=in.nextInt();
        while (t-->0){
            int n=in.nextInt();
            int length=0;
            int[]arr=new int[n];
            List<Integer>list=new ArrayList<>();
            for(int i=1;i<=n;i++){
                arr[i]=in.nextInt();
            }
            for(int i=0;i<n-1;i++){
                if(arr[i]<arr[i+1]){
                    length++;
                            list.add(arr[i]);
                }
            }
            System.out.println(length);
            System.out.println();
            for(int d:list){
                System.out.print(d+" ");

            }
        }
    }
}