import java.util.Arrays;


public abstract class Triangle implements TwoDObject, HasArea{
    protected Point point1;
    protected Point point2;
    protected Point point3;
    protected Line line1;
    protected Line line2;
    protected Line line3;

    public Triangle (Point p1, Point p2, Point p3){
        this.point1 = p1;
        this.point2 = p2;
        this.point3 = p3;
        this.line1 = new Line(p1,p2);
        this.line2 = new Line(p2,p3);
        this.line3 = new Line(p3,p1);
    }
    public Triangle (){
        Point point1 = new Point(0,0);
        Point point2 = new Point(1,1);
        Point point3 = new Point(2,2);

        this.line1 = new Line(point1,point2);
        this.line2 = new Line(point2,point3);
        this.line3 = new Line(point3,point1);
    }

    public double Circumference(){
        return this.line1.DistanceBetweenPoints()+this.line2.DistanceBetweenPoints()+this.line3.DistanceBetweenPoints();
    }

    public String CornerPositions(int amount){
        Point[] corners = {this.point1,this.point2,this.point3};
        if (amount > 3){
            amount = 3;
        }
        String coordinates = "";
        for (int i = 0; i < amount; i = i + 1){
            coordinates += "Point" + (i+1) + ": \n X coordinate: " + corners[i].xCoordinate + "\n Y coordinate: " + corners[i].yCoordinate +"\n \n";
        }
        return coordinates;
    }

    protected void MoveCorners(int corner, double xPosition, double yPosition){
        Point[] corners = {this.point1,this.point2,this.point3};
        corners[(corner-1)].xCoordinate = xPosition;
        corners[(corner-1)].yCoordinate = yPosition;
        CreateLine();
    }

    public double Area(){
        double s = Circumference()/2;
        return Math.sqrt(s*(s-this.line1.DistanceBetweenPoints())*(s-this.line2.DistanceBetweenPoints())*(s-this.line3.DistanceBetweenPoints()));
    }

    public String Uniformity(Triangle otherTriangle){
        Double[] sides = {this.line1.DistanceBetweenPoints(), this.line2.DistanceBetweenPoints(), this.line3.DistanceBetweenPoints()};
        Double[] otherSides = {otherTriangle.line1.DistanceBetweenPoints(), otherTriangle.line2.DistanceBetweenPoints(), otherTriangle.line3.DistanceBetweenPoints()};
        Arrays.sort(sides);
        Arrays.sort(otherSides);
        double scale = sides[0]/otherSides[0];
        if (sides[0].equals(otherSides[0]) && sides[1].equals(otherSides[1]) && sides[2].equals(otherSides[2])) {
            return "They are congruent";
        }
        else if (otherSides[1]*scale == sides[1] && otherSides[2]*scale == sides[2]){
            return "They are uniform";
        }
        return "They are not uniform";
    }


    public void MoveIn2DPlane(double xDistance, double yDistance){
        Point[] corners = {this.point1,this.point2,this.point3};
        for (int i = 0; i < 3; i++) {
            corners[i].xCoordinate += xDistance;
            corners[i].yCoordinate += yDistance;
        }
        CreateLine();
    }
    @Override
    public String toString(){
        String returnStr = "";
        Point[] corners = {this.point1,this.point2,this.point3};
        for (int i = 0; i < 3; i++){
            returnStr = returnStr + "( " + corners[i].xCoordinate + ", " + corners[i].yCoordinate + " ) ";
        }
        return returnStr;
    }
    protected void CreateLine(){
        this.line1 = new Line(this.point1,this.point2);
        this.line2 = new Line(this.point2,this.point3);
        this.line3 = new Line(this.point3,this.point1);
    }

}
