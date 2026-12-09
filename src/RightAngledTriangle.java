public class RightAngledTriangle extends Triangle{

    public RightAngledTriangle (Point point, double xLength, double yLength){
        this.point1 = point;
        this.point2 = new Point(point.xCoordinate+xLength, point.yCoordinate);
        this.point3 = new Point(point.xCoordinate, point.yCoordinate+yLength);
        CreateLine();
    }

    public double[] GetAngles(){
        double angle1 = Math.toDegrees(Math.acos(this.line1.DistanceBetweenPoints()/this.line2.DistanceBetweenPoints()));
        double angle2 = 90;
        double angle3 = Math.toDegrees(Math.acos(this.line3.DistanceBetweenPoints()/this.line2.DistanceBetweenPoints()));
        double angles[] = {angle1, angle2, angle3};
        return angles;

    }

}
