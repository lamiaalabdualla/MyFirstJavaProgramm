package arrays;
//I en array finns ett personnummer. Skapa ett program som kontrollerar att
//födelsedatum och de fyra sista siffrorna åtskiljs av ett bindestreck. Skriv ut ett
//felmeddelande om så ej är fallet.
public class personnummer {
    static void main(String[] args) {
        //19990101-1234

        char[] pnr = {'1','9','9','9','0','1','0','1','-','1','2','4','4'};

        System.out.println(pnr);
        System.out.println(pnr.length);


        if (pnr[8] != '-') System.out.println("Bindestreckt saknas");
        if (pnr[pnr.length-2] % 2 == 0 ) {
            System.out.println("Kvinna");
        } else System.out.println("Man");
    }

}
