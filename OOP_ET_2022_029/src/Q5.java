public class Q5 {
    public static void main(String[] args) {
        Circle outerCircle = new Circle(21);
        Circle innerCircle = new Circle(7);

        double outerCircleArea = outerCircle.computeArea();
        double innerCircleArea = innerCircle.computeArea();
        double shadedArea = outerCircleArea - innerCircleArea;

        double innercircumference = innerCircle.computeCircumference();
        double outercircumference = outerCircle.computeCircumference();

        System.out.println("shaded area = " + shadedArea);
        System.out.println("Circumference of inner circle  = "+innercircumference);
        System.out.println("Circumference of outer circle = "+outercircumference);

    }
}
