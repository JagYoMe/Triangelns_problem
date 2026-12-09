public class IsoscelesTriangle extends Triangle{

    public IsoscelesTriangle (Point point, double width, double height){
        this.point1 = point;
        this.point2 = new Point(point.xCoordinate+width/2,point.yCoordinate+height);
        this.point3 = new Point(point.xCoordinate+width,point.yCoordinate);
        CreateLine();
    }

    private double CountDegrees(){
        return Math.toDegrees(Math.acos((this.line3.DistanceBetweenPoints()/2)/this.line1.DistanceBetweenPoints())); //FIX!!!!!!!!!!
    }

    @Override
    public String toString(){
        return (super.toString() + "with base angle: " + CountDegrees() + " degrees");

    }
}
