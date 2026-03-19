public class Program12 {
    
    /** 
     * @param args
     */
    public static void main(String[] args) {
        double doubleNumber = 1.00d;

        //implicit
        int intNumber = doubleNumber;

        //explicit
        intNumber = (int) doubleNumber;

        
        System.out.println(intNumber);
    }
}
