import java.util.Scanner;

public class TextFormatter {
    public static void trimSpaces(StringBuilder str){
        for(int i = 1; i < str.length(); i++){
            if(str.charAt(i - 1) == ' ' && str.charAt(i) == ' '){
                str.deleteCharAt(i);
                i--;
            }
        }
    }

    public static boolean checkStringFormat(StringBuilder str){
        if(str.length() < 2){
            System.out.println("Ошибка! Длина строки должна быть больше 2х символов: " + str.length() + "\n");
            return false;
        }

        char [] punctuationMarks = {'.', ',', '!', '?', ';', ':', ' '};

        for(int i = 0; i < str.length(); i++){
            char symbol = str.charAt(i);
            boolean found = false;
            // По ASCII
            if((symbol >= 'A' && symbol <= 'Z') || (symbol >= 'a' && symbol <= 'z')){
                found = true;
            }
            // По Unicode
            if ((symbol >= 'А' && symbol <= 'я') || symbol == 'Ё' || symbol == 'ё') {
                found = true;
            }
            for(int j = 0; j < punctuationMarks.length; j++){
                if(symbol == punctuationMarks[j]){
                    found = true;
                }
            }
            if(!found){
                System.out.println("Ошибка! В строке нельзя использовать символ: " + symbol + "\n");
                return false;
            }
        }
        return true;
    }

    static String inputString(Scanner in, String str){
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
        str = in.nextLine();
        return str;
    }

    static String inputTarget(Scanner in, String target){
        System.out.println("╔═════════════════════════════════╗");
        System.out.println("║           ВВОД СИМВОЛА          ║");
        System.out.println("╠═════════════════════════════════╣");
        System.out.println("║ Требования:                     ║");
        System.out.println("║ • Любой символ (кроме пробела)  ║");
        System.out.println("║ • Будет взят первый символ      ║");
        System.out.println("║ • Регистр имеет значение        ║");
        System.out.println("╚═════════════════════════════════╝");
        System.out.print("Введите один символ: ");
        target = in.nextLine();
        return target;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String originalString = null;
        StringBuilder strBuilder = null;
        String target = " ";
        while (true) {
            originalString = inputString(in, originalString);
            strBuilder = new StringBuilder(originalString);
            //Проверка на пробелы
            trimSpaces(strBuilder);
            if(checkStringFormat(strBuilder)){
                break;
            }
        }
        while (true) {
            target = inputTarget(in, target);
            if(target.isEmpty()) {
                System.out.println("Ошибка! Искомый символ не может быть пустой\n");
                continue;
            }
            if(target.charAt(0) != ' ') {
                break;
            }
            System.out.println("Ошибка! Пробел нельзя использовать для поиска\n");
        }
        
        // Поиск подстроки
        for(int i = 0; i < strBuilder.length(); i++){
            if(strBuilder.charAt(i) == target.charAt(0)){
                strBuilder.setCharAt(i, ' ');
            }
        }
        
        trimSpaces(strBuilder);

        System.out.printf("\nВаша строка: [%s], Искомый символ: [%c]", originalString, target.charAt(0));

        if(strBuilder.toString().equals(originalString)) {
            System.out.println("\nСтрока не изменилась после преобразований");
            System.out.printf("Результат: [%s]%n", strBuilder);
        } else {
            System.out.printf("\nИсходная: [%s] → Результат: [%s]%n", originalString, strBuilder);
        }
        in.close();
    }
}
