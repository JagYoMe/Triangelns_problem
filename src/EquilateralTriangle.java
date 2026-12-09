public class EquilateralTriangle extends Triangle{

    public EquilateralTriangle (Point point, double length){
        this.point1 = point;
        this.point2 = new Point(point.xCoordinate+length, point.yCoordinate);
        this.point3 = new Point(point.xCoordinate+ 0.5 * length, point.yCoordinate + Math.sqrt(Math.pow(length, 2)-Math.pow(0.5*length, 2)));
        CreateLine();
    }
}
