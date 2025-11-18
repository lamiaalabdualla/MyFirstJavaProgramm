package MedStaffan.MerString;

public class StringManager {
    static void main(String[] args) {
        String myString = "some text";
        if(myString.equals("some text")) {
            System.out.println("Yes the text is the same!!");
            //do something
        }
        if(myString.length()==9) {
            System.out.println("The text is exactly 9 characters!!");
            //do something
        }
        System.out.println(myString.charAt(myString.length()-1));
    }
}
