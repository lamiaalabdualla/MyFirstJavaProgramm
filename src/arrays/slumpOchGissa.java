package arrays;

import java.util.Random;
import java.util.Scanner;

public class slumpOchGissa {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("Enter your number");
        int n = input.nextInt();

        System.out.print("Ange ett heltal n: ");
        int slumpTal = rand.nextInt(n + 1); // Ger tal mellan 0 och n (inklusive)
        System.out.println("Ett slumpmässigt tal mellan 0 och " + n + " är: " + slumpTal);


        System.out.println("Nu börjar 'Gissa talet'-spelet!");
        int hemligtTal = rand.nextInt(100) + 1; // Tal mellan 1 och 100
        int gissning;
        int antalFörsök = 0;

//        while {
//            System.out.print("Gissa ett tal mellan 1 och 100: ");
//            gissning = input.nextInt();
//            antalFörsök++;
//
//            if (gissning < hemligtTal) {
//                System.out.println("För lågt! Försök igen.");
//            } else if (gissning > hemligtTal) {
//                System.out.println("För högt! Försök igen.");
//            } else {
//                System.out.println("Rätt gissat! Talet var " + hemligtTal + ".");
//                System.out.println("Du klarade det på " + antalFörsök + " försök!");
//            }
//        } while (gissning != hemligtTal);
//
//        input.close();


    }
}
