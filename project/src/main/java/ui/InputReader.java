package ui;

import java.util.Scanner;

public class InputReader {

    private final Scanner scanner = new Scanner(System.in);

    public int readInt(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {
                System.out.println(
                        "Ошибка! Введите целое число."
                );
            }
        }
    }
    public double readPositiveDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim()
                    .replace(',', '.');

            try {

                double value = Double.parseDouble(input);

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println(
                        "Число должно быть положительным и конечным!"
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Ошибка! Введите корректное число."
                );
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
