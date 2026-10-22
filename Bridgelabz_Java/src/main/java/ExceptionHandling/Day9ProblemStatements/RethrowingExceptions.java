package ExceptionHandling.Day9ProblemStatements;

public class RethrowingExceptions {
    public static void performDivision(int numerator, int denominator) throws ArithmeticException{
        if(denominator==0) {
            throw new ArithmeticException("In perform dividion, division by 0 not possible");
        }
        double result=numerator/denominator;
        System.out.println(" Result: "+result);
    }

    public static void calculate(int numerator, int denominator) throws ArithmeticException{
        try{
            performDivision(numerator,denominator);
        }catch (ArithmeticException e){
            throw new ArithmeticException(" Caloculation failed: "+e.getMessage());
        }
    }

    private static void performDivision(int numerator) {
    }

    public static void main(String[] args){
        try{
            calculate(1,0);
        }catch (ArithmeticException e){
            System.out.println("Handled in main "+e.getMessage());
        }
    }
}
