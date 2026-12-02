//span of array
// import java.util.*;
// public class Array{
//     public static void main(String[] args){
//       Scanner sc = new Scanner(System.in);
//       int n = sc.nextInt();
//       int[] arr = new int[n];
//       for(int i = 0;i<n;i++){
//         arr[i] = sc.nextInt();
//       }
//      int max = arr[0];
//      int min = arr[0];
//      for(int i = 1; i<arr.length;i++){
    
//         if(arr[i]>max){
//             max = arr[i];
//         }
//         if(arr[i]<min){
//             min = arr[i];
//         }

//      }
//      int span = max - min;
//      System.out.println(span);

//     }
// }

import java.util.*;
public class Array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
    
        int [] arr= new int[n];
          System.out.println("Enter the Element:");
        for(int i =0;i<n; i++){

            arr[i] = sc.nextInt();
          
        }
        System.out.println("Enter the data:");
        int data = sc.nextInt();
        int idx=-1;
        for(int i = 0; i<arr.length;i++){
            if(arr[i]==data){
                idx = i;
                break;4
            }
        }
        System.out.println("Data is found at:"+ " "+ idx);

    }
}
