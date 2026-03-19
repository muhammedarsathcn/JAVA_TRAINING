public class Program7b {
    
    static int variable1 = 10;
    /** 
     * @param args
     */
    public static void main(String[] args) {
        Program7b obj = new Program7b();
        obj.printStaticVariables();
    }

    void printStaticVariables(){
        System.out.println(variable1);
    }
}
