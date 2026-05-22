import java.util.Scanner;

public class TextFormatter {
    public static boolean checkStringFormat(String str) {
        if (str.length() < 2) {
            System.out.println("Ошибка! Длина строки должна быть больше 2х символов: " + str.length() + "\n");

            return false;
        }

        if (!str.matches("[a-zA-Zа-яА-ЯёЁ.,!?;: ]+")) {

            System.out.println("Ошибка! Строка содержит недопустимые символы");

            return false;
        }

        return true;
    }

    static String inputString(Scanner in) {
        System.out.println("╔═════════════════════════════════╗");
        System.out.println("║           ВВОД СТРОКИ           ║");
        System.out.println("╠═════════════════════════════════╣");
        System.out.println("║ Допустимые символы:             ║");
        System.out.println("║ • Буквы латиница                ║");
        System.out.println("║ • Буквы кириллица               ║");
        System.out.println("║ • Знаки препинания (. , ! ? ; :)║");
        System.out.println("║ • Пробелы (только одиночные)    ║");
        System.out.println("╚═════════════════════════════════╝");
        System.out.print("Введите строку: ");
        return in.nextLine();
    }

    static String inputTarget(Scanner in) {
        System.out.println("╔═════════════════════════════════╗");
        System.out.println("║           ВВОД СИМВОЛА          ║");
        System.out.println("╠═════════════════════════════════╣");
        System.out.println("║ Требования:                     ║");
        System.out.println("║ • Любой символ (кроме пробела)  ║");
        System.out.println("║ • Регистр имеет значение        ║");
        System.out.println("╚═════════════════════════════════╝");
        System.out.print("Введите один символ: ");
        return in.nextLine();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String originalString = null;
        String resultString = null;
        String target = " ";

        while (true) {
            originalString = inputString(in);
            resultString = originalString.replaceAll("\\s+", " ");

            if (checkStringFormat(resultString)) {
                break;
            }
        }

        while (true) {
            target = inputTarget(in);

            if (target.isEmpty()) {
                System.out.println("Ошибка! Искомый символ не может быть пустой\n");

                continue;
            }
            if (target.length() > 1) {
                System.out.println("Ошибка! Нужно ввести только один символ\n");

                continue;
            }
            if (target.equals(" ")) {
                System.out.println("Ошибка! Пробел нельзя использовать для поиска\n");

                continue;
            }
            break;
        }

        resultString = resultString.replace(target, " ");
        resultString = resultString.replaceAll("\\s+", " ");

        System.out.printf("\nВаша строка: [%s], Искомый символ: [%c]", originalString, target.charAt(0));

        if (resultString.equals(originalString)) {
            System.out.println("\nСтрока не изменилась после преобразований");
            System.out.printf("Результат: [%s]%n", resultString);
        } else {
            System.out.printf("\nИсходная: [%s] → Результат: [%s]%n", originalString, resultString);
        }
        in.close();
    }
}
