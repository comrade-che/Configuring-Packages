public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(10, 10);

        Line line1 = new Line(p1, p2);

        Line line2 = line1.clone();

        System.out.println("Линии равны по equals? " + line1.equals(line2));
        System.out.println("Это разные объекты? " + (line1 != line2));

        line2.start.x = 999;

        System.out.println("Start оригинала: " + line1.start.x);
        System.out.println("Start клона: " + line2.start.x);
    }
}