public class Line {
    public Point startPoint;
    public Point endPoint;

    public Line (Point point1, Point point2){
        this.startPoint = point1;
        this.endPoint = point2;
    }

    public double DistanceBetweenPoints(){
        double x = endPoint.xCoordinate - startPoint.xCoordinate;
        double y = endPoint.yCoordinate - startPoint.yCoordinate;
        double distance = Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
        return distance;
    }

    public void Scale(double modifier){
        double xChange = (endPoint.xCoordinate - startPoint.xCoordinate)*(modifier - 1);
        double yChange = (endPoint.yCoordinate - startPoint.yCoordinate)*(modifier - 1);
        endPoint.xCoordinate += xChange;
        endPoint.yCoordinate += yChange;
    }

    public String Parallel(Line otherLine){
        double deltaX = endPoint.xCoordinate - startPoint.xCoordinate;
        double deltaY = endPoint.yCoordinate - startPoint.yCoordinate;
        double deltaXOther = otherLine.endPoint.xCoordinate - otherLine.startPoint.xCoordinate;
        double deltaYOther = otherLine.endPoint.yCoordinate - otherLine.startPoint.yCoordinate;
        if (deltaY/deltaX == deltaYOther/deltaXOther){
            return "Parallel";

        }
        return "Not parallel";
    }
}
