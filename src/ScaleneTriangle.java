public class ScaleneTriangle extends Triangle{

    public ScaleneTriangle (Point point1, Point point2, Point point3){
        this.point1 = point1;
        this.point2 = point2;
        this.point3 = point3;
        while (this.line1==this.line2 ||this.line2==this.line3||this.line3==this.line1){
            if (this.line1==this.line2){
                this.line1.Scale(1.5);
            }else if (this.line2==this.line3){
                this.line1.Scale(2);
            } else{
                this.line1.Scale(2.5);
            }
        }
        CreateLine();
    }

}
