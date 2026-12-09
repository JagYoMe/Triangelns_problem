public class Point {
    public double xCoordinate;
    public double yCoordinate;

    public Point(double x, double y) {
        this.xCoordinate = x;
        this.yCoordinate = y;
    }

    public double DistanceToOrigin(){
        double distance = Math.sqrt(Math.pow(xCoordinate,2)+Math.pow(yCoordinate,2));
        return distance;
    }

    public void MovePoint(double changeX, double changeY){
        this.xCoordinate += changeX;
        this.yCoordinate += changeY;
    }
}
