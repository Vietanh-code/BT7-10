public class Rectangle extends Shape{
    private int weidth;
    private int height;
    public int getHeight() {
        return height;
    }
    public void setHeight(int height) {
        this.height = height;
    }
    public int getWeidth() {
        return weidth;
    }
    public void setWeidth(int weidth) {
        this.weidth = weidth;
    }
    public Rectangle(Point centerPoint, int weidth, int height) {
        super(centerPoint);
        this.weidth = weidth;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "weidth=" + weidth +
                ", height=" + height +
                '}';
    }
}
