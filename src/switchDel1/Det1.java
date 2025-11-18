package switchDel1;

//Skapa ett program där användaren matar in en siffra (1-7) och programmet använder
//en switch-sats för att skriva ut motsvarande dag i veckan (1 är Måndag, 2 är Tisdag, etc.).

import java.util.Scanner;

public class Det1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange en siffra (1-7) för veckodag: ");
        int dag = scanner.nextInt();
        scanner.nextLine();
        String veckodag;
        switch (dag) {
            case 1:
                veckodag = "Måndag";
                break;
            case 2:
                veckodag = "Tisdag";
                break;
            case 3:
                veckodag = "Onsdag";
                break;
            case 4:
                veckodag = "Torsdag";
                break;
            case 5:
                veckodag = "Fredag";
                break;
            case 6:
                veckodag = "Lördag";
                break;
            case 7:
                veckodag = "Söndag";
                break;
            default:
                veckodag = "Ogiltig siffra! Ange ett tal mellan 1 och 7.";
                break;
        }
        System.out.println("Veckodagen är: " + veckodag);
        System.out.print("Ange en månad: ");
        String manad = scanner.nextLine().toLowerCase();

        String arstid;
        switch (manad) {
            case "december":
            case "januari":
            case "februari":
                arstid = "Vinter";
                break;
            case "mars":
            case "april":
            case "maj":
                arstid = "Vår";
                break;
            case "juni":
            case "juli":
            case "augusti":
                arstid = "Sommar";
                break;
            case "september":
            case "oktober":
            case "november":
                arstid = "Höst";
                break;
            default:
                arstid = "Okänd månad!";
                break;
        }

        System.out.println("Årstiden är: " + arstid);

        scanner.close();
    }
}

