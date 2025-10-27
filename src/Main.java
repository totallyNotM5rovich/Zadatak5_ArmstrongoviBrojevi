
public class Main {
    public static void main(String[] args) {
        //Armstrongovi brojevi od 1 do 10000
        int kolicina = 0;
        for (int broj = 1; broj < 10_000; broj++) {
            double sumaKubova = 0;
            int cijeliDio = broj;
            while (cijeliDio > 0) {
                sumaKubova += Math.pow(cijeliDio % 10, 3);
                cijeliDio /= 10;
            }
            if (broj == sumaKubova) {
                kolicina++;
                System.out.println(broj +  " je Armstrongov broj.");
            }
        }
        System.out.println("U skupu brojeva od 1 do 10 000 ukupno je " + kolicina + " Armstrongovih brojeva.");





        //Armstrongovi brojevi od 1 do 10000 ALTERNATIVNO RJESENJE 😂🤣😂
        int kolicinaV2 = 0;
        for (int broj = 1; broj < 10_000; broj++) { //iteriramo po brojevima 1 - 10000
            double sumaKubova = 0;
            for (int indexZnamenke = 0; indexZnamenke < Integer.toString(broj).length(); indexZnamenke++) { //pojedine znamenke ekstrahiram tako da broj pretvorim u string, te iteriram po tom stringu
                sumaKubova += Math.pow(Integer.parseInt(String.valueOf(Integer.toString(broj).charAt(indexZnamenke))), 3); //posto metoda parseInt() ocekuje string pojedine znamenke (koje su char) potrebno je pretvoriti (metodom .valueOf())
            }

            if ( broj == sumaKubova ) { //Armstrongovi brojevi
                System.out.println(broj +  " je Armstrongov broj.");
                kolicinaV2++;
            }

            //
            //TLDR iteracija po string reprezentaciji broja umjesto racunanja
            //
        }
        System.out.println("U skupu brojeva od 1 do 10 000 ukupno je " + kolicinaV2 + " Armstrongovih brojeva.");




        //Zbroj brojeva djeljivih sa 7 u skupu od 1 do 10000
        int i = 1;
        int sumaBrojevaDjeljivihSa7 = 0;
        do {
            if (i % 7 == 0) {
                sumaBrojevaDjeljivihSa7 += i;
            }
            i++;
        } while (i < 10_000);
        System.out.println(sumaBrojevaDjeljivihSa7);
    }
}