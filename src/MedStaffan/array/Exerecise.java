package MedStaffan.array;

public class Exerecise {
    static void main(String[] args) {
//        Skapa ett program som innehåller en array med fem namn
//        type[] varName = {value, value, value};

//        String [] names = {"Amanda", "Beatrice", "Caeser", "David", "Elin"};
        String[] names = new String[5];

        names [0] = "Amanda";
        names [1] = "Beatrice";
        names [2] = "Caeser";
        names [3] = "David";
        names [4] = "Elin";


//        Skriv ut det första och sista namnet
//        System.out.println(names[0]);
//        System.out.println(names[4]);

        for(int i =0; i< names.length; i++) {
            System.out.println(names[i]);
        }

        String myString = "hej på dig";
        String[] stringArray = myString.split(" ");
        for(int i = 0; i< stringArray.length; i++) {
            System.out.println(stringArray[i]);
        }





    }

}
