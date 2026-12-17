import java.util.Scanner;

interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void resizeWidth(int width) {
        this.width = width;
    }

    public void resizeHeight(int height) {
        this.height = height;
    }

    void display() {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter initial width and height:");
        Rectangle r = new Rectangle(sc.nextInt(), sc.nextInt());
        System.out.println("Before resizing:");
        r.display();

        System.out.println("Enter new width and height:");
        r.resizeWidth(sc.nextInt());
        r.resizeHeight(sc.nextInt());
        System.out.println("After resizing:");
        r.display();
    }
}
