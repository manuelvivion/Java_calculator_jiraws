public class Calculator {

   /*
    // methode addition
    public double addition(double number1, double number2) {
        return number1 + number2;
    }

    // methode soustraction
    public double soustraction (double number1, double number2) {
        return number1 - number2;
    }

    // methode multiplication
    public double multiplication (double number1, double number2)  {
        return number1 * number2;
    }

    // methode division
    public double division (double number1, double number2) throws Exception {
        if(number2==0){
            throw new Exception("Division par zéro n'est pas autorisée.");
        }
        else{
        return number1 / number2;
        }
    }*/

    //Méthode globale
    public double calculer(double number1, double number2, Operation operation) throws Exception {
        if(operation == Operation.DIVIDE && number2 == 0){
            throw new Exception("Division par zéro n'est pas autorisée.");
        }
        return switch (operation) {
            case ADD -> number1 + number2;
            case SUBTRACT -> number1 - number2;
            case MULTIPLY -> number1 * number2;
            case DIVIDE -> number1 / number2;
        };
    }
}
