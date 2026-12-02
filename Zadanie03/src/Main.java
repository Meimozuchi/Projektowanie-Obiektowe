import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //zadanie1
        System.out.print("Podaj dodatnią liczbę całkowitą: ");
        int n1 = scanner.nextInt();

        System.out.print("Liczby nieparzyste nie większe od " + n1 + ": ");
        for (int i = 1; i <= n1; i += 2) {
            System.out.print(i);
            if (i + 2 <= n1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println();

        //zadanie2
        System.out.print("Podaj dodatnią liczbę całkowitą n: ");
        long n2 = scanner.nextLong();

        System.out.println("Potęgi liczby 2 nie większe od " + n2 + ":");
        for (long power = 1; power <= n2; power *= 2) {
            System.out.println(power);
            if (power > n2 / 2) {
                break;
            }
        }
        System.out.println();

        //zadanie3
        System.out.println("Podawaj liczby całkowite (0 kończy wprowadzanie):");
        long sum3 = 0;
        while (true) {
            long value = scanner.nextLong();
            if (value == 0) {
                break;
            }
            sum3 += value;
        }
        System.out.println("Suma podanych liczb: " + sum3);
        System.out.println();

        //zadanie4
        System.out.println("Podawaj liczby całkowite (0 kończy wprowadzanie):");
        long sum4 = 0;
        long min4 = Long.MAX_VALUE;
        long max4 = Long.MIN_VALUE;
        int count4 = 0;
        while (true) {
            long value = scanner.nextLong();
            if (value == 0) {
                break;
            }
            sum4 += value;
            count4++;
            if (value < min4) {
                min4 = value;
            }
            if (value > max4) {
                max4 = value;
            }
        }
        if (count4 == 0) {
            System.out.println("Nie podano żadnej liczby.");
        } else {
            System.out.println("Najmniejsza liczba: " + min4);
            System.out.println("Największa liczba: " + max4);
            System.out.println("Suma największej i najmniejszej: " + (max4 + min4));
            System.out.println("Średnia arytmetyczna: " + ((double) sum4 / count4));
        }
        System.out.println();

        //zadanie5
        Random random = new Random();
        int target = random.nextInt(100) + 1;
        System.out.println("Komputer wylosował liczbę z zakresu 1..100.");
        System.out.print("Podaj swoją propozycję: ");

        while (true) {
            int guess = scanner.nextInt();
            if (guess > target) {
                System.out.println("Podałeś za dużą wartość");
            } else if (guess < target) {
                System.out.println("Podałeś za małą wartość");
            } else {
                System.out.println("Gratulacje! Odgadłeś liczbę " + target + ".");
                break;
            }
            System.out.print("Podaj kolejną propozycję: ");
        }
        System.out.println();

        //zadanie6
        System.out.print("Podaj znak wypełnienia prostokąta: ");
        char fill = scanner.next().charAt(0);

        System.out.print("Podaj współrzędną x lewego górnego rogu: ");
        int x = scanner.nextInt();
        System.out.print("Podaj współrzędną y lewego górnego rogu: ");
        int y = scanner.nextInt();
        System.out.print("Podaj długość boku a (szerokość): ");
        int a = scanner.nextInt();
        System.out.print("Podaj długość boku b (wysokość): ");
        int b = scanner.nextInt();

        for (int row = 1; row <= y + b - 1; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 1; col <= x + a - 1; col++) {
                boolean insideRectangle = row >= y && row < y + b
                        && col >= x && col < x + a;
                line.append(insideRectangle ? fill : ' ');
            }
            System.out.println(line);
        }
        System.out.println();

        //zadanie7
        System.out.print("Podaj wysokość choinki n > 0: ");
        int n7 = scanner.nextInt();

        for (int row = 1; row <= n7; row++) {
            int spaces = n7 - row;
            int stars = 2 * row - 1;
            System.out.println(" ".repeat(spaces) + "*".repeat(stars));
        }
        System.out.println();

        //zadanie8
        System.out.print("Podaj liczbę całkowitą n >= 0: ");
        int n8 = scanner.nextInt();

        if (n8 < 0) {
            System.out.println("Silnia jest określona tylko dla liczb nieujemnych.");
        } else {
            long factorial = 1;
            for (int i = 2; i <= n8; i++) {
                factorial *= i;
            }
            System.out.println(n8 + "! = " + factorial);
        }
        System.out.println();

        //zadanie9
        System.out.print("Podaj słowo: ");
        String word = scanner.next();
        String lowerWord = word.toLowerCase();

        boolean isPalindrome = true;
        for (int i = 0; i < lowerWord.length() / 2; i++) {
            char left = lowerWord.charAt(i);
            char right = lowerWord.charAt(lowerWord.length() - 1 - i);
            if (left != right) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Tak, słowo \"" + word + "\" jest palindromem.");
        } else {
            System.out.println("Nie, słowo \"" + word + "\" nie jest palindromem.");
        }
        System.out.println();

        //zadanie10
        outer:
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                continue;
            }
            for (int j = 1; j <= 10; j++) {
                System.out.print(j + " ");
                if (j > i) {
                    continue outer;
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
