import java.util.Arrays;

public class Program5 {
    /** 
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(Arrays.toString(args));
        if(args[0].equals("Production"))
            System.out.println("You are accessing live website");
        if(args[0].equals("Developement"))
            System.out.println("Your website is live in localhost");

    }
}
