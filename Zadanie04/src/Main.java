import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //zadanie1
        int[] evenNumbers = {2, 4, 6, 8, 10, 12};
        int[] oddNumbers = {1, 3, 5, 7, 9};

        System.out.print("Co drugi element pierwszej tablicy: ");
        for (int i = 0; i < evenNumbers.length; i += 2) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        System.out.print("Co drugi element drugiej tablicy: ");
        for (int i = 0; i < oddNumbers.length; i += 2) {
            System.out.print(oddNumbers[i] + " ");
        }
        System.out.println();

        //zadanie2
        int[] numbers2 = {15, -3, 42, 8, 27, 101, 64};
        int max2 = numbers2[0];
        for (int i = 1; i < numbers2.length; i++) {
            if (numbers2[i] > max2) {
                max2 = numbers2[i];
            }
        }
        System.out.println("Największa liczba w tablicy: " + max2);

        //zadanie3
        String[] words3 = {"java", "tablice", "programowanie", "komputer"};
        System.out.println("Elementy tablicy wielkimi literami:");
        for (String word : words3) {
            System.out.println(word.toUpperCase());
        }

        //zadanie4
        String[] words4 = new String[5];
        System.out.println("Podaj pięć słów:");
        for (int i = 0; i < words4.length; i++) {
            words4[i] = scanner.next();
        }

        System.out.println("Słowa od końca, z literami od końca:");
        for (int i = words4.length - 1; i >= 0; i--) {
            System.out.println(new StringBuilder(words4[i]).reverse());
        }

        //zadanie5
        int[] numbers5 = new int[8];
        System.out.println("Podaj osiem liczb:");
        for (int i = 0; i < numbers5.length; i++) {
            numbers5[i] = scanner.nextInt();
        }

        for (int i = 0; i < numbers5.length - 1; i++) {
            for (int j = 0; j < numbers5.length - 1 - i; j++) {
                if (numbers5[j] > numbers5[j + 1]) {
                    int temp = numbers5[j];
                    numbers5[j] = numbers5[j + 1];
                    numbers5[j + 1] = temp;
                }
            }
        }

        System.out.print("Posortowana tablica: ");
        for (int i = 0; i < numbers5.length; i++) {
            System.out.print(numbers5[i]);
            if (i < numbers5.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        //zadanie6
        int[] numbers6 = new int[5];
        System.out.println("Podaj pięć liczb:");
        for (int i = 0; i < numbers6.length; i++) {
            numbers6[i] = scanner.nextInt();
        }

        for (int i = 0; i < numbers6.length; i++) {
            if (numbers6[i] < 0) {
                System.out.println(numbers6[i] + "! - silnia nie jest określona dla liczb ujemnych");
            } else {
                long factorial = 1;
                for (int j = 2; j <= numbers6[i]; j++) {
                    factorial *= j;
                }
                System.out.println(numbers6[i] + "! = " + factorial);
            }
        }

        //zadanie7
        String[] array7a = {"Ala", "ma", "kota"};
        String[] array7b = {"Ala", "ma", "kota"};

        boolean same7 = array7a.length == array7b.length;
        if (same7) {
            for (int i = 0; i < array7a.length; i++) {
                if (!array7a[i].equals(array7b[i])) {
                    same7 = false;
                    break;
                }
            }
        }

        if (same7) {
            System.out.println("Tablice są takie same.");
        } else {
            System.out.println("Tablice nie są takie same.");
        }

        //zadanie8
        int[] numbers8 = new int[10];
        for (int i = 0; i < numbers8.length; i++) {
            numbers8[i] = random.nextInt(21) - 10;
        }

        System.out.print("Tablica: ");
        for (int i = 0; i < numbers8.length; i++) {
            System.out.print(numbers8[i]);
            if (i < numbers8.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        int min8 = numbers8[0];
        int max8 = numbers8[0];
        long sum8 = 0;
        for (int number : numbers8) {
            if (number < min8) {
                min8 = number;
            }
            if (number > max8) {
                max8 = number;
            }
            sum8 += number;
        }
        double average8 = (double) sum8 / numbers8.length;

        int below8 = 0;
        int above8 = 0;
        for (int number : numbers8) {
            if (number < average8) {
                below8++;
            }
            if (number > average8) {
                above8++;
            }
        }

        System.out.println("Najmniejszy element: " + min8);
        System.out.println("Największy element: " + max8);
        System.out.println("Średnia arytmetyczna: " + average8);
        System.out.println("Elementy mniejsze od średniej: " + below8);
        System.out.println("Elementy większe od średniej: " + above8);

        System.out.print("Tablica w odwrotnej kolejności: ");
        for (int i = numbers8.length - 1; i >= 0; i--) {
            System.out.print(numbers8[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println();

        //zadanie9
        int[] numbers9 = new int[20];
        for (int i = 0; i < numbers9.length; i++) {
            numbers9[i] = random.nextInt(10) + 1;
        }

        System.out.print("Wylosowana tablica: ");
        for (int i = 0; i < numbers9.length; i++) {
            System.out.print(numbers9[i]);
            if (i < numbers9.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        for (int value = 1; value <= 10; value++) {
            int count = 0;
            for (int number : numbers9) {
                if (number == value) {
                    count++;
                }
            }
            String forma = count == 1 ? " raz" : " razy";
            System.out.println(value + " występuje " + count + forma);
        }

        scanner.close();
    }
}
