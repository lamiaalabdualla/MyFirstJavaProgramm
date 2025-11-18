package MedStaffan;

public class exercise {
    static void main(String[] args) {

       /*
       Jämför två tal. Om det första är större än det andra skriv ut ”Första talet är störst”,
       samt ”Andra talet är störst” om det är tvärt om
       */

        int number1 = 10;
        int number2 = 5;

   if (number1  > number2) {
       System.out.println("Första talet är störst" );
   }
   if (number1 < number2) {
       System.out.println("Andra talet är störst");
   }


   /* Jämför två tal. Om det första är jämt delbart med det andra skriv ut ”Jämt delbart”,
   annars skriv ut ”Inte jämt delbart”
   */
        if( number1 % number2 == 0) {
            System.out.println("Jämt delbart");
        } else {

            System.out.println("Inte jämt delbart");
        }
    }
}
