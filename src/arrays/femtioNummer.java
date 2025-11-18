package arrays;

import java.util.Scanner;

public class femtioNummer {

    static void main(String[] args) {


        int [] nummer = { 1, 2, 4, 8, 16 , 73, 2, 45645, 234, 4563, 23}; //skriv in 50 tal
        System.out.println(nummer);


        int [] nbrArr = new int [50];
        //[plats] = värde

        nbrArr [0] = 1;// startvärde Arrays

        for( int i =0 ; i <50; i++){
            nbrArr[i] = nbrArr[i] *2; //doublar föregående siffra
        }
        System.out.println(nbrArr);

        for( int i=0; i < nbrArr.length; i++) {
            System.out.println(nbrArr[i]);
        }

        //int []




 //       Scanner myScan =new Scanner(System.in);
   //     int [] nbrArrScan = new int [50];
     //   for (int i =1; i <50; i++){
       //     nbrArrScan[i] = myScan.nextInt();
        // }
    }
}
