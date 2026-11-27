
import java.util.Scanner;

public class main{

    static void sayHello(){
        System.out.println("\nHello, Java!");
    }

    //------------------------------------------------------------------------------------------------//

    static void makeTea(){
        System.out.println("\n===========================================================");
        System.out.println("\nPouring tea...");
        System.out.println("\nAdding pearls...");
        System.out.println("\nSealing the cup. Enjoy your milk tea!");

    }

    //------------------------------------------------------------------------------------------------//

    static void makeWintermelon(String size, int sugarLevel, boolean addPearls){
        System.out.println("\n===========================================================");
        System.out.println("Making " + size + "wintermelon drink " + sugarLevel +"% sugar" + (addPearls ? " with pearls." : " without pearls."));

    }

    //------------------------------------------------------------------------------------------------//

    static String makeYakultTea(String size, int sugarLevel, boolean addPearls){
        return size + "yakult tea, " + sugarLevel +"% sugar";
    }

     //------------------------------------------------------------------------------------------------//

    static int computerPrice(int cups, int pricePerCup) {
    return cups * pricePerCup;
    }

    //////////////////////////////////////////MAIN/////////////////////////////////////////////////////


    public static void main (String[] args) {

        Scanner scanner = new Scanner (System.in);

        sayHello();
        sayHello();
        
        makeWintermelon("Large ", 50, true);    
        makeWintermelon("Medium ", 100, false);

        System.out.println("\n-----------------------------------------------------------");

        makeTea();

        System.out.println("\n-----------------------------------------------------------");

        String drink = makeYakultTea("Large ", 25, true);
        System.out.println("\nYour drink is: " + drink);

        System.out.println("\n-----------------------------------------------------------");

        int total = computerPrice(3, 50);
        System.out.println("\nTotal price: $" + total);
        
    }
}
