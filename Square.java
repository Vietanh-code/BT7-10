import java.nio.channels.Pipe;

public class Square extends Shape {
    private int side;
    public int getSide() {
        return side;
    }
    public void setSide(int side) {
        this.side = side;
    }
    public Square(Point centerPoint, int side) {
        super(centerPoint);
        this.side = side;
    }

    @Override
    public String toString() {
        return "Square{" +
                "side=" + side +
                '}';
    }
}
