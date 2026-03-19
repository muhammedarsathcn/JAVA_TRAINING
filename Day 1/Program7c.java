public class Program7c {
    public Program7c(int number){
        System.out.println("Inside the one arg constructor"+number);

    }

   
    /** 
     * @param args
     */
    public static void main(String[] args) {
        Program7c obj = new Program7c(  10);
        Program7c obj2 = new Program7c();
        
    }
    
}
