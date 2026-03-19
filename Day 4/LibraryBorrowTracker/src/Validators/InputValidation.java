package Validators;

/**
 * class to handle input validation
 */
public class InputValidation {

    /**
     * validator to validate the bookName
     * @param input to validate this
     * @param name is the actual name of the input
     * @return bookName validated bookName
     * */
    public  String validateBook(String input, String name) throws Exception{
        if(input == null || input.isBlank()){
            throw new Exception(name+" is not valid");
        }
        return input;
    }
}
