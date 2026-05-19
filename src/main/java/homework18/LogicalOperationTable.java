package java.homework18;
public class LogicalOperationTable {
    static void task1Version1(){
        System.out.println("\nРешение задачи 1 первый вариант");
        System.out.println("P\tQ\tP AND Q\tP OR Q\tP XOR Q\tNOT P");

        boolean [] arrayP = {false, true, false, true};
        boolean [] arrayQ = {false, false, true, true};

        for(int i = 0; i < 4; i++){
            boolean and, or, hor, notP;
            and = arrayP[i] & arrayQ[i];
            or = arrayP[i] | arrayQ[i];
            hor = arrayP[i] ^ arrayQ[i];
            notP = !arrayP[i];

            System.out.println(arrayP[i] + "\t" + arrayQ[i] + "\t" + and + "\t" + or + "\t" + hor + "\t" + notP);
        }
    }
    
    static void task1Version2(){
        System.out.println("\nРешение задачи 1 второй вариант");
        System.out.println("P\tQ\tP AND Q\tP OR Q\tP XOR Q\tNOT P");

        boolean P, Q;

        P = false; Q = false;
        System.out.println(P + "\t" + Q + "\t" + (P & Q) + "\t" + (P | Q) + "\t" + (P ^ Q) + "\t" + (!P));

        P = true; Q = false;
        System.out.println(P + "\t" + Q + "\t" + (P & Q) + "\t" + (P | Q) + "\t" + (P ^ Q) + "\t" + (!P));

        P = false; Q = true;
        System.out.println(P + "\t" + Q + "\t" + (P & Q) + "\t" + (P | Q) + "\t" + (P ^ Q) + "\t" + (!P));

        P = true; Q = true;
        System.out.println(P + "\t" + Q + "\t" + (P & Q) + "\t" + (P | Q) + "\t" + (P ^ Q) + "\t" + (!P));
    }

    static  void task2(){
        System.out.println("\nРешение задачи 2");
        float boa = 3.8F;
        float parrots;
        float monkeys;
        float elephant;
        float totalHeight;

        parrots = boa / 38;
        monkeys = boa / 5;
        elephant = boa / 2;
        totalHeight = boa + parrots + monkeys + elephant;

        System.out.println("Рост удава = " + boa + " м");
        System.out.println("Рост попугая = " + parrots + " м");
        System.out.println("Рост мартышки = " + monkeys + " м");
        System.out.println("Рост слонёнка = " + elephant + " м");
        System.out.println("Общий рост = " + totalHeight + " м");
    }

    public static void main(String[] args) {
        task1Version1();
        task1Version2();
        task2();
    }
}
