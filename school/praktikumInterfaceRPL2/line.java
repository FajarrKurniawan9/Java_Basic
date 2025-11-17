package praktikumInterfaceRPL2;

public class line implements relation {
    private double x1, x2, y1, y2;

    public line(double x1, double x2, double y1, double y2) {
        this.x1 = x1;
        this.x2 = x2;
        this.y1 = y1;
        this.y2 = y2;
    }

    public double getLength() {
        double length = Math.sqrt((x1 - x2) * (x2 - x1) + (y2 - y1) * (y2 - y1));
        return length;
    }

    @Override
    public boolean isGreater(Object a, Object b) {
        double alen = ((line) a).getLength();
        double blen = ((line) b).getLength();
        return (alen > blen);
    }

    @Override
    public boolean isLess(Object a, Object b) {
        double alen = ((line) a).getLength();
        double blen = ((line) b).getLength();
        return (alen < blen);
    }

    @Override
    public boolean isEquale(Object a, Object b) {
        double alen = ((line) a).getLength();
        double blen = ((line) b).getLength();
        return (alen == blen);
    }
}
