// public class SumElement{
//     public static void main(String[]args){
//         int sum=0;
//         int[]arr={2,5,4,3};
//         for (int i= 0;i<arr.length;i++){
//             sum+=arr[i];
//         }
//          System.out.println(sum);
//     }
// }
import java.util.*;
public class SumElement{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n=sc.nextInt();
        int[]arr=new int[n];
        //input
        System.out.println("enter array element");
        for (int i= 0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for (int i= 0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println(sum);
    }
}