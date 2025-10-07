public abstract class Shape {
    private Point centerPoint;
    protected static int a = 0; // đếm số hình tạo ra;
    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        a++;
    }
    public Point getCenterPoint() {
        return centerPoint;
    }
    public void setCenterPoint(Point centerPoint) {
        this.centerPoint = centerPoint;
    }
    public static int getA() {
        return a;
    }
}

