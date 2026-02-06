class ValidationService{
    public static int validateInput(String input) throws InvalidInputException{
        try{
            int value=Integer.parseInt(input);
            if(value<1 || value>100)
            {
                throw new InvalidInputException("Numbers should be 1 AND 100 ONLY");
            }
            return value;

        }
        catch(NumberFormatException e){
            throw new InvalidInputException("Invalid input. Please enter numbers only");           
        }
    }
}