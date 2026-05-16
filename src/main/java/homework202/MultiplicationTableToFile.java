import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MultiplicationTableToFile {
    static int getIntValue(Scanner in, String text){
        while (true) {
            System.out.print(text);
            if(in.hasNextInt()){
                return in.nextInt();
            }
            else{
                System.out.println("Ошибка! Введите целое число.");
                in.next();
            }
        }
    }

    static int getIntStep(Scanner in, String text){
        while (true) {
            System.out.print(text);
            if(in.hasNextInt()){
                int value = in.nextInt();
                if (value != 0){
                    return value;
                }
                else{
                    System.out.println("Ошибка! Шаг не может быть равен 0");
                }
                
            }
            else{
                System.out.println("Ошибка! Введите целое число");
                in.next();
            }
        }
    }

    static int getCellWidth(int number) {
        String data = String.valueOf(number);
        return data.length(); 
    }

    static int searchMaxValue(int [][] array, int size){
        int maxWidth = 0;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                int width = getCellWidth(array[i][j]);

                if (width > maxWidth) {
                    maxWidth = width;
                }
            }
        }
        return maxWidth;
    }

    static void printMatrix(int [][] array, int size){
        int maxWidth = searchMaxValue(array, size);

        for (int i = 0; i < size; i++){
            for(int j=0; j < size; j++){
                    
                System.out.printf("%" + (maxWidth + 2) + "d", array[i][j]);
            }
            System.out.println();
        }
    }

    static void writeToFile(int[][] array, int size) {
        try (BufferedWriter tableWriter = new BufferedWriter(new FileWriter("MultiplicationTable.txt"))) {

            int maxWidth = String.valueOf(searchMaxValue(array, size)).length();

            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    String formatted = String.format("%" + (maxWidth + 4) + "d", array[i][j]);
                    tableWriter.write(formatted);
                }
                tableWriter.newLine();
            }
        }
        catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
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
        int [][] array = new int[size][size];
        for (int i = 1; i < size; i++){
            array[i][0] = tmp;
            array[0][i] = tmp;
            tmp += step;
        }

        if (tmpValue != secondValue){
            array[size - 1][0] = secondValue;
            array[0][size - 1] = secondValue;
        }

        // Перемножение
        for (int i = 1; i < size; i++){
            for (int j = 1; j < size; j++){
                array[i][j] = array[i][0] * array[0][j];
            }
        }

        printMatrix(array, size);
        writeToFile(array, size);
          
        in.close();
    }
}
