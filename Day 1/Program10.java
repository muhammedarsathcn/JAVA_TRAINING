import java.util.Arrays;

public class Program10 {
    String name;
    public Program10(String name){
name = this.name;
    }
    /** 
     * @param args
     */
    public static void main(String[] args) {
        int number = 10;
        int[] arr = new int[5];
        Program10 obj = new Program10("Arsath");
         System.out.println("Before changing the value in proofFunction of number "+number);
        System.out.println("Before changing the value in proofFunction of array "+Arrays.toString(arr));
        System.out.println("Before changing the value in proofFunction of Object "+obj.name);

        proofFunction(number, arr, obj);
        System.out.println("After changing the value in proofFunction of number "+number);
        System.out.println("After changing the value in proofFunction of array "+Arrays.toString(arr));
        System.out.println("After changing the value in proofFunction of Object "+obj.name);



    }

    /** 
     * @param number
     * @param arr
     * @param obj
     */
    static void proofFunction(int number, int[] arr,Program10 obj){
        number = 20;
        arr[4]= 1;
        obj.name = "Muhammed";
    }
}
