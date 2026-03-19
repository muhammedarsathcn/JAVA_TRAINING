

import java.util.Arrays;
import java.util.Scanner;

public class Program3 {
    /** 
     * @param args
     */
    public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);

 System.out.print("Enter the default size : ");
 int defaultSize = sc.nextInt();

 int[] arr = new int[defaultSize];

 System.out.println("Enter the new size : ");
   int newSize = sc.nextInt();


changeArraySize(arr,newSize);
sc.close();
    }

    /** 
     * @param arr
     * @param newSize
     */
    static void changeArraySize(int[] arr, int newSize){
        int[] newArray = new int[newSize];

        for(int i = 0; i < arr.length;i++){
            newArray[i] = arr[i];
        }
        for(int i : newArray){
            System.out.println(i);
        }
        System.out.println(Arrays.toString(newArray));

    }
}
