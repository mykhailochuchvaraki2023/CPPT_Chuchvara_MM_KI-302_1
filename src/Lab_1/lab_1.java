package Lab_1;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;

/**
 * Клас {@code lab_1} містить метод для побудови
 * квадратної матриці з рівнобедреним трикутником,
 * заповненим заданим символом.
 */
public class lab_1 {

    /**
     * Конструктор за замовчуванням для класу {@code lab_1}.
     */
    public lab_1() {
    }

    /**
     * Головний метод програми.
     *
     * @param args аргументи командного рядка
     * @throws UnsupportedEncodingException якщо виникає помилка кодування UTF-8
     */
    public static void main(String[] args) throws UnsupportedEncodingException {
        PrintStream out = new PrintStream(System.out, true, UTF_8);

        out.println("Введіть розмір квадратної матриці: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        out.println("Введіть символ-заповнювач: ");
        in.nextLine(); // очищає буфер
        String filler = in.nextLine();

        if (filler.length() != 1) {
            out.println("\nСимвол-заповнювач введено невірно.");
            System.exit(0);
        }

        char c = filler.charAt(0);
        char[][] arr = new char[n][n];

        // Заповнення матриці
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // умова для рівнобедреного трикутника знизу
                if (j >= (n - 1 - i) && j <= (n - 1 + i) - (n - 1)) {
                    arr[i][j] = c;
                } else {
                    arr[i][j] = ' ';
                }
            }
        }

        // Вивід матриці у консоль
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                out.print(arr[i][j] + "\t");
            }
            out.println();
        }

        in.close();
        out.close();
    }
}
