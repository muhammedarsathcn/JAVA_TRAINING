protected class base{
    /** 
     * @return String
     */
    String Method(){
return "Wow";
    }
}

class derived{
    public void useD(){
        base z = new base();
        System.out.println("base Says: "+z.Method());
    }
}

