import java.util.Scanner;

public class MultiplicationTable {
    static int getIntValue(Scanner in, String text) {
        while (true) {
            System.out.print(text);
            if (in.hasNextInt()) {
                return in.nextInt();
            } else {
                System.out.println("Ошибка! Введите целое число.");
                in.next();
            }
        }
    }

    static int getIntStep(Scanner in, String text) {
        while (true) {
            int value = getIntValue(in, text);
            if (value != 0) {
                return value;
            } else {
                System.out.println("Ошибка! Шаг не может быть равен 0");
            }
        }
    }

    static void multiplyArray(int[][] array) {
        for (int i = 1; i < array.length; i++) {
            for (int j = 1; j < array[i].length; j++) {
                array[i][j] = array[i][0] * array[0][j];
            }
        }
    }

    static int getCellWidth(int number) {
        String data = String.valueOf(number);
        return data.length();
    }

    static int searchMaxValue(int[][] array) {
        int maxWidth = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {

                int width = getCellWidth(array[i][j]);

                if (width > maxWidth) {
                    maxWidth = width;
                }
            }
        }
        return maxWidth;
    }

    static void printArray(int[][] array) {
        int maxWidth = searchMaxValue(array);

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length; j++) {

                System.out.printf("%" + (maxWidth + 2) + "d", array[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int size = 2;

        int firstValue = getIntValue(in, "Введите первое число: ");
        int secondValue = getIntValue(in, "Введите второе число: ");
        int step = getIntStep(in, "Введите шаг: ");

        if ((firstValue < secondValue && step < 0) ||
                (firstValue > secondValue && step > 0)) {

            System.out.println("Ошибка! Для данного диапазона шаг указан неверно.");
            return;
        }

        int tmpValue = firstValue;

        while ((step > 0 && tmpValue < secondValue) ||
                (step < 0 && tmpValue > secondValue)) {
            size++;
            tmpValue += step;
        }

        // Заполнения массива 1 строки и 1 столбца
        int tmp = firstValue;
        int[][] array = new int[size][size];
        for (int i = 1; i < size; i++) {
            array[i][0] = tmp;
            array[0][i] = tmp;
            tmp += step;
        }

        if (tmpValue != secondValue) {
            array[size - 1][0] = secondValue;
            array[0][size - 1] = secondValue;
        }

        multiplyArray(array);
        printArray(array);

        in.close();
    }
}