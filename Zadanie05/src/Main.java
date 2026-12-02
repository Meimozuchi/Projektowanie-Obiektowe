import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //zadanie1
        System.out.print("Podaj ciąg znaków: ");
        String text1 = scanner.nextLine();

        if (text1.isEmpty()) {
            System.out.println("Liczba wystąpień ostatniego znaku: 0");
        } else {
            char lastChar = text1.charAt(text1.length() - 1);
            int count1 = 0;
            for (int i = 0; i < text1.length(); i++) {
                if (text1.charAt(i) == lastChar) {
                    count1++;
                }
            }
            System.out.println("Liczba wystąpień ostatniego znaku: " + count1);
        }

        //zadanie2
        System.out.print("Podaj ciąg znaków: ");
        String text2 = scanner.nextLine();
        System.out.println("Odwrócony ciąg: " + new StringBuilder(text2).reverse());

        //zadanie3
        System.out.print("Podaj tekst z liczbami: ");
        String text3 = scanner.nextLine();

        int sum3 = 0;
        int currentNumber = 0;
        boolean inNumber = false;

        for (int i = 0; i < text3.length(); i++) {
            char character = text3.charAt(i);
            if (Character.isDigit(character)) {
                currentNumber = currentNumber * 10 + (character - '0');
                inNumber = true;
            } else if (inNumber) {
                sum3 += currentNumber;
                currentNumber = 0;
                inNumber = false;
            }
        }
        if (inNumber) {
            sum3 += currentNumber;
        }

        int digitSum3 = 0;
        int value3 = sum3;
        do {
            digitSum3 += value3 % 10;
            value3 /= 10;
        } while (value3 > 0);

        System.out.println("Suma cyfr wyniku: " + digitSum3);

        //zadanie4
        System.out.print("Podaj wyrażenie arytmetyczne: ");
        String expression4 = scanner.nextLine();

        int balance = 0;
        boolean correct4 = true;

        for (int i = 0; i < expression4.length(); i++) {
            char character = expression4.charAt(i);
            if (character == '(') {
                balance++;
            } else if (character == ')') {
                balance--;
                if (balance < 0) {
                    correct4 = false;
                    break;
                }
            }
        }
        if (balance != 0) {
            correct4 = false;
        }

        if (correct4) {
            System.out.println("OK");
        } else {
            System.out.println("Błędne sparowanie nawiasów");
        }

        //zadanie5
        System.out.print("Podaj łańcuch znaków do zaszyfrowania: ");
        String text5 = scanner.nextLine();
        System.out.print("Podaj przesunięcie: ");
        int shift5 = Integer.parseInt(scanner.nextLine().trim());

        StringBuilder encrypted5 = new StringBuilder();
        for (int i = 0; i < text5.length(); i++) {
            char character = text5.charAt(i);
            if (character >= 'a' && character <= 'z') {
                int shifted = ((character - 'a' + shift5) % 26 + 26) % 26;
                encrypted5.append((char) ('a' + shifted));
            } else {
                encrypted5.append(character);
            }
        }

        System.out.println("Zaszyfrowany tekst: " + encrypted5);

        scanner.close();
    }
}
