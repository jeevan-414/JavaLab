class Shape {
    String name;
    Shape(String name) { this.name = name; }
    void draw() { System.out.println("Drawing Shape"); }
    void erase() { System.out.println("Erasing Shape"); }
}

class Circle extends Shape {
    Circle() { super("Circle"); }
    @Override
    void draw() { System.out.println("Drawing " + name); }
    @Override
    void erase() { System.out.println("Erasing " + name); }
}

class Triangle extends Shape {
    Triangle() { super("Triangle"); }
    @Override
    void draw() { System.out.println("Drawing " + name); }
    @Override
    void erase() { System.out.println("Erasing " + name); }
}

class Square extends Shape {
    Square() { super("Square"); }
    @Override
    void draw() { System.out.println("Drawing " + name); }
    @Override
    void erase() { System.out.println("Erasing " + name); }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {new Shape("Shape"), new Circle(),
                          new Triangle(), new Square()};
        for (Shape s : shapes) {
            s.draw();
            s.erase();
        }
    }
}
