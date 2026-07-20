public class Main {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle(8, 5);

        Circle circle = new Circle(4);

        Triangle triangle = new Triangle(6, 4, 5, 5);

        System.out.println("Rectangle");
        System.out.println("Area = " + rectangle.area());
        System.out.println("Perimeter = " + rectangle.perimeter());

        System.out.println();

        System.out.println("Circle");
        System.out.println("Area = " + circle.area());
        System.out.println("Perimeter = " + circle.perimeter());

        System.out.println();

        System.out.println("Triangle");
        System.out.println("Area = " + triangle.area());
        System.out.println("Perimeter = " + triangle.perimeter());
    }
}
