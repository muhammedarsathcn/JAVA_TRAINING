public class Program2 {

//static variable Declaration
    static int staticInteger = 1;
    static byte staticByte =1;
    static short staticShort =1;
    static float staticFloat = 1.00f;
    static double staticDouble = 1.0d;
    

    //instance variable Declaration
    byte instanceByte = 1;
    short instanceShort = 2;
    int instanceInteger = 2;
    float instanceFloat = 2.0f;
    double instanceDouble = 2.0d;
    char instanceChar = 'a';
    boolean instanceBoolean = true;
    /** 
     * @param args
     */
    public static void main(String[] args) {
        int localInt = 1;
        float localFloat = 1.0f;
        double localDouble = 1.0d;
        char localChar = 'a';
        boolean localBoolean = false;


        //implicit typeCasting
        long l = localInt;
        System.out.println("Value of l "+l);

        double implicitdouble = l;
        System.out.println("Value of ImplicitFloat "+implicitdouble);


        //explicit Conversion
        int explicitConversion = (int)implicitdouble;
        System.out.println("Value of explicitConversion "+explicitConversion);
        

        System.out.println("Value of Static Integer "+staticInteger);
        System.out.println("Value of InstanceInteger "+new Program2().instanceInteger);
    }
}
