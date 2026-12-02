public class Main {

    public static void main(String[] args) {
        //zadanie1
        System.out.println("Silnia 5 iteracyjnie: " + silniaIteracyjnie(5));
        System.out.println("Silnia 5 rekurencyjnie: " + silniaRekurencyjnie(5));
        System.out.println("Silnia 0 iteracyjnie: " + silniaIteracyjnie(0));
        System.out.println("Silnia 0 rekurencyjnie: " + silniaRekurencyjnie(0));

        //zadanie2
        System.out.println("Fibonacci(7) iteracyjnie: " + fibonacciIteracyjnie(7));
        System.out.println("Fibonacci(7) rekurencyjnie: " + fibonacciRekurencyjnie(7));

        //zadanie3
        System.out.println("Pozycja znaku 'm' w \"Ala ma kota\": " + strPos("Ala ma kota", 'm'));
        System.out.println("Pozycja znaku 'z' w \"Ala ma kota\": " + strPos("Ala ma kota", 'z'));

        //zadanie4
        System.out.println("flipCase(\"Ala Ma Kota\"): " + flipCase("Ala Ma Kota"));

        //zadanie5
        System.out.println("strFind(\"Ala ma kota\", \"ma\"): " + strFind("Ala ma kota", "ma"));
        System.out.println("strFind(\"Ala ma kota\", \"Ala ma kota\"): "
                + strFind("Ala ma kota", "Ala ma kota"));
        System.out.println("strFind(\"Ala ma kota\", \"\"): " + strFind("Ala ma kota", ""));
        System.out.println("strFind(\"Pies\", \"jakis napis\"): " + strFind("Pies", "jakis napis"));
        System.out.println("strFind(\"Ala ma kota\", \"pies\"): " + strFind("Ala ma kota", "pies"));

        //zadanie6
        System.out.println("Liczba słów w \"Ala ma kota\": " + wordCount("Ala ma kota"));
        System.out.println("Liczba słów w \"  Ala   ma  kota  \": "
                + wordCount("  Ala   ma  kota  "));

        //zadanie7
        String[] slowa = podzielNaSlowa("Ala ma kota");
        System.out.print("Podzielone słowa: ");
        for (int i = 0; i < slowa.length; i++) {
            System.out.print(slowa[i]);
            if (i < slowa.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        //zadanie8
        System.out.println("strFindAndCount(\"Ala ma kota\", \"ma\"): "
                + strFindAndCount("Ala ma kota", "ma"));
        System.out.println("strFindAndCount(\"mama ma kota\", \"ma\"): "
                + strFindAndCount("mama ma kota", "ma"));
        System.out.println("strFindAndCount(\"Ala mmaa ma kota\", \"ma\"): "
                + strFindAndCount("Ala mmaa ma kota", "ma"));
        System.out.println("strFindAndCount(\"Ala ma kota\", \"Asia\"): "
                + strFindAndCount("Ala ma kota", "Asia"));
    }

    static long silniaIteracyjnie(int n) {
        if (n < 0) {
            return -1;
        }
        long wynik = 1;
        for (int i = 2; i <= n; i++) {
            wynik *= i;
        }
        return wynik;
    }

    static long silniaRekurencyjnie(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return 1;
        }
        return n * silniaRekurencyjnie(n - 1);
    }

    static long fibonacciIteracyjnie(int n) {
        if (n == 0) {
            return 1;
        }
        long poprzedni = 1;
        long aktualny = 2;
        for (int i = 2; i <= n; i++) {
            long nastepny = poprzedni + aktualny;
            poprzedni = aktualny;
            aktualny = nastepny;
        }
        return aktualny;
    }

    static long fibonacciRekurencyjnie(int n) {
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return 2;
        }
        return fibonacciRekurencyjnie(n - 2) + fibonacciRekurencyjnie(n - 1);
    }

    static int strPos(String text, char z) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == z) {
                return i;
            }
        }
        return -1;
    }

    static String flipCase(String text) {
        StringBuilder wynik = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char znak = text.charAt(i);
            if (Character.isLowerCase(znak)) {
                wynik.append(Character.toUpperCase(znak));
            } else if (Character.isUpperCase(znak)) {
                wynik.append(Character.toLowerCase(znak));
            } else {
                wynik.append(znak);
            }
        }
        return wynik.toString();
    }

    static int strFind(String gdzie, String co) {
        if (co.isEmpty()) {
            return 0;
        }
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean pasuje = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    pasuje = false;
                    break;
                }
            }
            if (pasuje) {
                return i;
            }
        }
        return -1;
    }

    static int wordCount(String text) {
        int liczbaSlow = 0;
        boolean wSlowia = false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isWhitespace(text.charAt(i))) {
                if (!wSlowia) {
                    liczbaSlow++;
                    wSlowia = true;
                }
            } else {
                wSlowia = false;
            }
        }
        return liczbaSlow;
    }

    static String[] podzielNaSlowa(String tekst) {
        String[] slowa = new String[wordCount(tekst)];
        int indeksSlowa = 0;
        StringBuilder slowo = new StringBuilder();
        boolean wSlowia = false;

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);
            if (!Character.isWhitespace(znak)) {
                slowo.append(znak);
                wSlowia = true;
            } else if (wSlowia) {
                slowa[indeksSlowa++] = slowo.toString();
                slowo.setLength(0);
                wSlowia = false;
            }
        }
        if (wSlowia) {
            slowa[indeksSlowa] = slowo.toString();
        }
        return slowa;
    }

    static int strFindAndCount(String gdzie, String co) {
        if (co.isEmpty()) {
            return 0;
        }
        int liczba = 0;
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean pasuje = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    pasuje = false;
                    break;
                }
            }
            if (pasuje) {
                liczba++;
            }
        }
        return liczba;
    }
}
