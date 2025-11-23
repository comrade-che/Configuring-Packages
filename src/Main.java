import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {

    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Укажите два числа X и Y в параметрах командной строки.");
            return;
        }

        double result = power(args[0], args[1]);
        System.out.println("Результат: " + result);
    }
}