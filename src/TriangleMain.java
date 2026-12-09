public class TriangleMain {

    public static void main(String[] args){

        //Point
        Point point1= new Point(0,0);
        Point point2 = new Point(3,4);
        Point point3 = new Point(-3,-4);
        Point point4= new Point(-1,-1);
        Point point5 = new Point(2,2);
        Point point6 = new Point(3,3);
        Point point7 = new Point(5,0);
        Point point8 = new Point(1,1);

        //Lines
        Line line1 = new Line(point4,point5);
        Line line2 = new Line(point1,point6);
        Line line3 = new Line(point1,point7);

        //Triangle
        RightAngledTriangle triangle1 = new RightAngledTriangle(point8, 3, 4);
        EquilateralTriangle triangle2 = new EquilateralTriangle(point8, 3 );

        //1
        System.out.println("\n");
        System.out.println("Test Point");
        System.out.println("Check if DistanceToOrigin() works:");
        System.out.println(point2.DistanceToOrigin() == 5);
        System.out.println(point3.DistanceToOrigin() == 5);
        // b och c)
        System.out.println("Check if MovePoint() works:");
        point2.MovePoint(3,3);
        System.out.println(point2.yCoordinate==7);
        System.out.println(point2.xCoordinate==6);
        System.out.println("\n");

        //2
        System.out.println("Test Line");
        System.out.println("Check if DistanceBetweenPoints() works:");
        System.out.println(line1.DistanceBetweenPoints()==Math.sqrt(18));
        //b)
        System.out.println(("Check if Scale() works:"));
        line1.Scale(2);
        System.out.println(line1.DistanceBetweenPoints()==Math.sqrt(72));
        //c)
        System.out.println(("Check if Parallel() works:"));
        System.out.println(line1.Parallel(line2).equals("Parallel"));
        System.out.println(line1.Parallel(line3).equals("Not parallel"));
        System.out.println("\n");

        //3
        System.out.println("Test Triangle");
        System.out.println(triangle1.toString().equals("( 1.0, 1.0 ) ( 4.0, 1.0 ) ( 1.0, 5.0 ) "));
        //b)
        System.out.println("Check if Circumference() works:");
        System.out.println(triangle1.Circumference()==12);
        //c)
        System.out.println("Check if Area() works:");
        System.out.println(triangle1.Area()==6);
        //d)
        System.out.println("Same as in a) so if a works this works");
        //e)
        System.out.println("Check if GetAngles() works:");
        if (triangle1.GetAngles()[0] <= 53.1302 && triangle1.GetAngles()[0] >= 53.1300 && triangle1.GetAngles()[1] == 90 && triangle1.GetAngles()[2] >= 36.86988 && triangle1.GetAngles()[2] <= 36.8699){
            System.out.println("true");
        }else {
            System.out.println("false");
        }

        //   F) ####################################################################################
        System.out.println();
        System.out.println("Test EquillateralTriangle (all should be false");
        System.out.println(triangle2.toString().equals("( 1.0, 1.0 ) ( 4.0, 1.0 ) ( 1.0, 5.0 ) "));
        //b)
        System.out.println("Check if Circumference() works:");
        System.out.println(triangle2.Circumference()==12);
        //c)
        System.out.println("Check if Area() works:");
        System.out.println(triangle2.Area()==6);
        //d)


    }
}
