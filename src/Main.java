import java.util.Scanner;

public class Main {

    // Méthode pour lire un double depuis la console, en boucle, avec validation et gestion des erreurs
    public static double lireDouble(Scanner scanner, String message) {
        double valeur = 0;
        boolean valide = false;

        while (!valide) {
            System.out.print(message);

            // en fait on saisie une string, pour pouvoir gérer le point et la virgule
            String saisie = scanner.nextLine().trim();

            // remplacer la virgule par un point
            saisie = saisie.replace(',', '.');

            try {
                valeur = Double.parseDouble(saisie);
                valide = true;
            } catch (NumberFormatException e) {
                System.out.println("❌ Erreur : veuillez entrer un nombre valide (ex: 3.14 ou 3,14)");
            }
        }
        return valeur;
    }

    // Méthode de "confort" pour formater les doubles : si c'est un entier, on affiche sans décimales, sinon on affiche avec 2 décimales seulement
    public static String formatDouble(double nombre) {
        if (nombre == (int) nombre) {
            return String.valueOf((int) nombre);
        } else {
            return String.format("%.2f", nombre);
        }
    }

    // Méthode principale du programme
    public static void main(String[] args) {

        //instance pour gérer les calculs
        Calculator calculator = new Calculator();

        //Entrée dans le programme
        // Première invitation :
        System.out.println("------------------------------------------------------");
        System.out.println("------------------------------------------------------");
        System.out.println("Bienvenue dans le programme CALCULATOR !");
        System.out.println("------------------------------------------------------");

        // Déclarations
        Scanner scanner = new Scanner(System.in);

        String choixOperation = "" ;

        boolean sortieVolontaire = false; // c'est la variable qui nous permet de mettre fin au programme en sortant de la boucle principale,

        //Début du bouclage principal
        while (!sortieVolontaire){

                System.out.println("Choisissez une opération : +, -, *, / ou tapez 'quit' pour quitter.");
                System.out.print("Votre choix : ");
                choixOperation = scanner.nextLine();
                Operation operation = Operation.fromSymbol(choixOperation);

                while (operation == null) { // tant que l'opération n'est pas valide et que l'utilisateur ne veut pas quitter
                    // traiter le cas où l'utilisateur veut quitter (choix d'opération == 'quit')
                    if (choixOperation.equalsIgnoreCase("quit")) {
                        sortieVolontaire = true;
                        break; // Sortir de la boucle de validation
                    }
                    System.out.println("Votre choix est invalide.");
                    System.out.println("Choisissez une opération : +, -, *, / ou tapez 'quit' pour quitter.");
                    choixOperation = scanner.nextLine();
                    operation = Operation.fromSymbol(choixOperation);
                }

               if (!sortieVolontaire){  // Ici on sait que l'opération est valide et que l'utilisateur ne veut pas quitter

                //On demande le premier nombre
                   //validation gérée dans la méthode lireDouble, qui boucle tant que l'utilisateur ne saisit pas un nombre valide
                   double number1 = lireDouble(scanner, "Entrez le premier nombre : ");
                //On demande le second nombre
                   //validation gérée dans la méthode lireDouble, qui boucle tant que l'utilisateur ne saisit pas un nombre valide
                   double number2 = lireDouble(scanner, "Entrez le deuxième nombre : ");

                   // ici on sait que les deux nombres sont valides, on peut faire le calcul
                   double resultat = 0;

                   try {
                       // J'ai changé la méthode calculer, on transmet l'ENUM operation, et c'est la méthode "calculer" qui gère le switch pour faire le bon calcul
                       resultat = calculator.calculer(number1, number2, operation);
                       System.out.println("------------------------------------------------------");
                       System.out.println("Résultat de votre opération : " +formatDouble(number1) + " " + choixOperation + " " + formatDouble(number2) + " = " + formatDouble(resultat));
                       System.out.println();
                   }
                   catch(Exception e){
                       System.out.println("Une erreur est survenue lors du calcul : " + e.getMessage());
                   }

                   //là on remonte au début de la boucle, pour proposer à l'utilisateur de faire une nouvelle opération ou de quitter :
                   System.out.println("------------------------------------------------------");
                   System.out.println("-------------- Nouvelle Opération --------------------");
                   System.out.println("------------------------------------------------------");

               } // fin du traitement d'une opération

        } // fin boucle principale : sortie volontaire ou nouvelle opération

        System.out.println("Merci d'avoir utilisé CALCULATOR. Au revoir !");
        System.out.println("------------------------------------------------------");
        System.out.println("------------------------------------------------------");
        scanner.close();
    } // fin du programme
}