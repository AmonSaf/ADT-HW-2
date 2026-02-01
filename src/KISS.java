// Избегание ненужного вложения кода
class NumberProcessor {
    public void processNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}

// Избегание ненужного использования LINQ
class NumberPrinter {
    public void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;

        for (int n : numbers) {
            if (n > 0) {
                System.out.println(n);
            }
        }
    }
}

// Избегание избыточного использования исключений
class MathUtils {
    public int divide(int a, int b) {
        if (b == 0) return 0; // проверка вместо try/catch
        return a / b;
    }
}

// Главный класс для проверки
class MainKISS {
    public static void main(String[] args) {
        int[] nums = {3, -2, 0, 5};

        NumberProcessor processor = new NumberProcessor();
        processor.processNumbers(nums);

        NumberPrinter printer = new NumberPrinter();
        printer.printPositiveNumbers(nums);

        MathUtils math = new MathUtils();
        System.out.println("10 / 2 = " + math.divide(10, 2));
        System.out.println("10 / 0 = " + math.divide(10, 0));
    }
}
