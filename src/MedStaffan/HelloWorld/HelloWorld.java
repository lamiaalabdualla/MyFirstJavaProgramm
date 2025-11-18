package MedStaffan.HelloWorld;

import java.util.Scanner;

public class HelloWorld {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String text = scan.nextLine();

        //int number = Integer.parseInt(scan.nextLine());
        //System.out.println(number);
        System.out.println(text);



        HelloWorldPrinter hwp = new HelloWorldPrinter();
        //hwp.print();
        hwp.printManyTimes(30);

        //hwp.printManyTimes(4);

    }
}
