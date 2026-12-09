public class Main {

    public static void main(String[] args) {
        Point point1 = new Point(5,5);
        Point point2 = new Point(5,10);
        Line line1 = new Line(point1,point2);
        Triangle triangle1 = new IsoscelesTriangle(point1, 8, 4);
        /* System.out.println(point1.DistanceToOrigin());
        point1.MovePoint(-1,-2);
        System.out.println(point1.DistanceToOrigin());
        System.out.println(line1.DistanceBetweenPoints());
        line1.Scale(0.5);
        System.out.println(line1.DistanceBetweenPoints());
        System.out.println(line1.Parallel(line2));
        //triangle1.MoveCorners(1,2,6);
        System.out.println(triangle1.Circumference());
        System.out.println(triangle1.CornerPositions(3));
        System.out.println(triangle1.Area());
        System.out.println(triangle1.Uniformity(triangle2));

         */
        System.out.println(triangle1.toString());
    }
}