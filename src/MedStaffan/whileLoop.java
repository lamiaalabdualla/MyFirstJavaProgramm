package MedStaffan;

public class whileLoop {
    static void main(String[] args) {

       // int day =1;
       // int number=1;

      //  while(day <= 31) {
          //  System.out.println( day + "January");
            //day = day + 1;
        //}

      //  System.out.println();
      //  System.out.println();

       // while( number <= 100) {
       //     System.out.println( number );
         //   number = number +1;
        //}

        //Skriv ut alla jämna tal ifrån 1-100

        int number= 2;

        while (number <=100) {

            System.out.println( number);
            number = number + 2;
        }

        System.out.println();

        //Skriv ut alla fibonnacci-tal ifrån 1-100. Fibonnacci-tal är de två senaste talen adderat
        // och börjar med 1, 1 som första två tal. Exempel: 1, 1, 2, 3, 5, 8, 13, 21…

        int first = 1;
        System.out.print( first + " , " );
        int second=1;

        while ( second <= 100) {

            System.out.print( second + " , ");
            int third =  first + second;
            first = second;
            second = third;

        }







    }


}
