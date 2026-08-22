class Area {

    // Square
    double area(int side) {
        return side * side;
    }

    // Rectangle
    double area(int length, int width) {
        return length * width;
    }

    // Circle
    double area(double radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Area a = new Area();

        System.out.println("Area of Square: " + a.area(5));
        System.out.println("Area of Rectangle: " + a.area(10, 5));
        System.out.println("Area of Circle: " + a.area(7.0));
    }
}