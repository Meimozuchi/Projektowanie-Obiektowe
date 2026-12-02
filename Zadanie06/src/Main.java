public class Main {

    public static void main(String[] args) {
        //zadanie1
        System.out.println("Wiek: " + wiek());

        //zadanie2
        System.out.println("Imię: " + imie());

        //zadanie3
        sumaRoznicaIloczyn(15, 4);

        //zadanie4
        System.out.println("Czy 10 jest parzysta: " + czyParzysta(10));
        System.out.println("Czy 7 jest parzysta: " + czyParzysta(7));

        //zadanie5
        System.out.println("Czy 30 jest podzielna przez 3 i 5: " + czyPodzielnaPrzez3i5(30));
        System.out.println("Czy 12 jest podzielna przez 3 i 5: " + czyPodzielnaPrzez3i5(12));

        //zadanie6
        System.out.println("3 do potęgi 3: " + doPotegi3(3));

        //zadanie7
        System.out.println("Pierwiastek kwadratowy z 81: " + pierwiastek(81));

        //zadanie8
        System.out.println("Czy z 3, 4, 5 można zbudować trójkąt prostokątny: "
                + czyTrojkatProstokatny(3, 4, 5));
        System.out.println("Czy z 3, 4, 6 można zbudować trójkąt prostokątny: "
                + czyTrojkatProstokatny(3, 4, 6));

        //zadanie9
        System.out.println("Ostatni znak słowa \"Witaj\": " + ostatniZnak("Witaj"));

        //zadanie10
        System.out.println("Czy \"kajak\" jest palindromem: " + czyPalindrom("kajak"));
        System.out.println("Czy \"Kajak\" jest palindromem: " + czyPalindrom("Kajak"));
        System.out.println("Czy \"kot\" jest palindromem: " + czyPalindrom("kot"));

        //zadanie11
        System.out.println("Suma elementów tablicy: "
                + sumaTablicy(new int[]{1, 7, 20, 100}));

        //zadanie12
        System.out.println("Liczba wystąpień znaku 'a': "
                + zliczWystapienia("Ala ma kota", 'a'));
    }

    static int wiek() {
        return 18;
    }

    static String imie() {
        return "Wojciech";
    }

    static void sumaRoznicaIloczyn(double a, double b) {
        System.out.println("Suma: " + (a + b));
        System.out.println("Różnica: " + (a - b));
        System.out.println("Iloczyn: " + (a * b));
    }

    static boolean czyParzysta(int liczba) {
        return liczba % 2 == 0;
    }

    static boolean czyPodzielnaPrzez3i5(int liczba) {
        return liczba % 3 == 0 && liczba % 5 == 0;
    }

    static int doPotegi3(int liczba) {
        return liczba * liczba * liczba;
    }

    static double pierwiastek(double liczba) {
        return Math.sqrt(liczba);
    }

    static boolean czyTrojkatProstokatny(double a, double b, double c) {
        double najdluzszy = Math.max(a, Math.max(b, c));
        double sumaKwadratow = a * a + b * b + c * c;
        return Math.abs(sumaKwadratow - 2 * najdluzszy * najdluzszy) < 1e-9;
    }

    static char ostatniZnak(String tekst) {
        if (tekst.isEmpty()) {
            return '\0';
        }
        return tekst.charAt(tekst.length() - 1);
    }

    static boolean czyPalindrom(String tekst) {
        String malymiLiterami = tekst.toLowerCase();
        for (int i = 0; i < malymiLiterami.length() / 2; i++) {
            if (malymiLiterami.charAt(i) != malymiLiterami.charAt(malymiLiterami.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }

    static int sumaTablicy(int[] liczby) {
        int suma = 0;
        for (int liczba : liczby) {
            suma += liczba;
        }
        return suma;
    }

    static int zliczWystapienia(String tekst, char znak) {
        int liczba = 0;
        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == znak) {
                liczba++;
            }
        }
        return liczba;
    }
}
