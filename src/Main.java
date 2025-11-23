public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(10, 20);
        Point p2 = new Point(10, 20);
        Point p3 = p1.clone(); // Клонирование

        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));

        System.out.println(p1 == p3);
        System.out.println(p1.equals(p3));
    }
}