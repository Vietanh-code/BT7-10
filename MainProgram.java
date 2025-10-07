import java.lang.reflect.Array;
import java.util.ArrayList;

public class MainProgram {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle(new Point(3,5), 5, 6));
        shapes.add(new Square(new Point(1, 2), 8 ));
        shapes.add(new Circle(new Point(1, 6), 3));
        System.out.println("Số lượng hình đã khởi tạo: " + Shape.getA());
        for (Shape s : shapes) {
            System.out.println(s);
        }
        for (Shape s : shapes) {
            System.out.println(s.getCenterPoint());
        }
    }
}
