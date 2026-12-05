package semestr1.practice11;
import java.util.ArrayList;
import java.util.List;

public class practice11 {
    public static void main(String[] args) {
        System.out.println("Завдання 1");
        demonstrateWrapperTwins();

        System.out.println("Завдання 2");
        showCompilerUnderTheHood();

        System.out.println("Завдання 3");
        String[] inputs = {"120", "-45", "300", "abc", "1024", ""};
        List<Integer> result = parseNumbersFromStrings(inputs);
        System.out.println("Результуючий список: " + result);

        System.out.println("Завдання 4");
        printWrapperLimits();
        findMinAndMax(result);

        System.out.println("Завдання 5");
        testIntegerPool();

        System.out.println("Завдання 6");
        temperatures();

        System.out.println("Завдання 7");
        List<Integer>digits = extractDigitsFromText("Server-04: CPU 85%, RAM 16GB");
        parseDoubles();
        System.out.println("Цифри: " + digits);

        System.out.println("Завдання 8");
        convertNumberSystems(45);

        System.out.println("Завдання 9");
        compareArrayAndList();

        System.out.println("Завдання 10");
        List<Integer> capacities = traceArrayListCapacity(100);
    }
    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        ArrayList<Integer> capacities = new ArrayList<>();
        int capacity = 10;
        capacities.add(capacity);

        return capacities;
    }







    public static void compareArrayAndList() {
        ArrayList<String> dynamicList = new ArrayList<>();
        dynamicList.add("Київ");
        dynamicList.add("Львів");
        dynamicList.add("Одеса");
        dynamicList.add("Харків");
        dynamicList.add("Дніпро");
        dynamicList.add(1, "Kaki");
        dynamicList.add(2, "2");
        dynamicList.remove(0);
        System.out.println("ArrayList: " + dynamicList);
    }




    public static void convertNumberSystems(int number){
        System.out.println(Integer.toBinaryString(number));
        System.out.println(Integer.toOctalString(number));
        System.out.println(Integer.toHexString(number));
        System.out.println(Integer.parseInt("101010", 2));
        System.out.println(Integer.parseInt("FF", 16));
    }













    public static void parseDoubles() {
        double temp = Double.parseDouble("36.6");
        Double price = Double.valueOf("99.95");
        System.out.println("parseDouble: " + temp);
        System.out.println("valueOf: " + price);

        double d = 0.0 / 0.0;
        double inf = 1.0 / 0.0;
        System.out.println("0.0 / 0.0 = " + d + ", isNaN: " + Double.isNaN(d));
        System.out.println("1.0 / 0.0 = " + inf + ", isInfinite: " + Double.isInfinite(inf));
    }
    public static List<Integer> extractDigitsFromText(String text) {
        ArrayList<Integer> digits = new ArrayList<>();
        for (char ch : text.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.add(Character.getNumericValue(ch));
            }
        }
        return digits;
    }





















    public static int sumIgnoringNulls(List<Integer> list){
        int sum = 0;
        for (Integer element : list){
            if(element != null){
                sum += element;

            }
        }
        return sum;
    }
    public static void temperatures(){
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(22);
        temperatures.add(null);
        temperatures.add(15);
        temperatures.add(null);
        temperatures.add(20);
        System.out.println("Температури: " + temperatures);
        try {
            int t = temperatures.get(2);
            System.out.println("t = " + t);
        } catch (NullPointerException e) {
            System.out.println("Помилка! На індексі 2 лежить null, а null.intValue() викликати неможливо");
        }

    }
    public static void testIntegerPool(){
        Integer a = 100;
        Integer b = 100;
        System.out.println("100:a==b ->" + (a == b));
        System.out.println("100: a.equals(b) -> " + a.equals(b));
        Integer x = 250;
        Integer y = 250;
        System.out.println("250: x == y -> " + (x == y));
        System.out.println("250: x.equals(y) -> " + x.equals(y));


    }
    public static void findMinAndMax(List<Integer> numbers) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Мінімум: " + min);
        System.out.println("Максимум: " + max);
    }

    public static void printWrapperLimits(){
        System.out.println("Byte:    від " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("Short:   від " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("Integer: від " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("Long:    від " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);


    }
    public static List<Integer> parseNumbersFromStrings(String[] inputs){
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        for (String str : inputs) {
            try {
                int value = Integer.parseInt(str);
                sum += value;

                Integer boxed = Integer.valueOf(str);
                numbers.add(boxed);

                System.out.println("\"" + str + "\" -> OK");
            } catch (NumberFormatException e) {
                System.out.println("Попередження: \"" + str + "\" — не число, пропускаємо");
            }
        }
        System.out.println("Сума: " + sum);
        return numbers;

    }

    public static void demonstrateWrapperTwins(){

        Byte byteObj = Byte.valueOf((byte)(10));
        Short     shortObj  = Short.valueOf((short) 500);
        Integer   intObj    = Integer.valueOf(42);
        Long      longObj   = Long.valueOf(100L);
        Float     floatObj  = Float.valueOf(3.14f);
        Double    doubleObj = Double.valueOf(2.718);
        Character charObj   = Character.valueOf('A');
        Boolean   boolObj   = Boolean.valueOf(true);
        Object[] wrappers = {byteObj, shortObj, intObj, longObj, floatObj, doubleObj, charObj, boolObj};
        for (Object obj : wrappers) {
            System.out.println(obj + " -> " + obj.getClass().getSimpleName());
        }
    }
    public static void showCompilerUnderTheHood(){
        System.out.println("Як пишемо ми");
        int a = 42;
        Integer boxed = a;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(100);
        int unboxed = list.get(0);
        System.out.println("boxed = " + boxed + ", unboxed = " + unboxed);

        System.out.println("Як бачить компілятор ");
        int a2 = 42;
        Integer boxed2 = Integer.valueOf(a2);           // явная упаковка
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(Integer.valueOf(100));                // явная упаковка
        int unboxed2 = list2.get(0).intValue();         // явная распаковка
        System.out.println("boxed2 = " + boxed2 + ", unboxed2 = " + unboxed2);

        System.out.println("--- Double ---");
        Double dBox = 3.14;                     // неявно
        double dPrim = dBox;
        Double dBox2 = Double.valueOf(3.14);    // явно
        double dPrim2 = dBox2.doubleValue();
        System.out.println("неявно: " + dPrim + ", явно: " + dPrim2);

        System.out.println("--- Boolean ---");
        Boolean bBox = true;                    // неявно
        boolean bPrim = bBox;
        Boolean bBox2 = Boolean.valueOf(true);  // явно
        boolean bPrim2 = bBox2.booleanValue();
        System.out.println("неявно: " + bPrim + ", явно: " + bPrim2);
    }


}
