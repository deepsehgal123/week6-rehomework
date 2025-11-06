package week6_hw;

public class WallMain {
    public static void main(String[] args) {

        // Create Wall object using parameterized constructor
        Wall wall = new Wall(5, 4);
        System.out.println("area= " + wall.getArea());

        // Change height to a negative value
        wall.setHeight(-1.5);
        System.out.println("width= " + wall.getWidth());
        System.out.println("height= " + wall.getHeight());
        System.out.println("area= " + wall.getArea());
    }
}

// Separate class with logic methods
class Wall {

    // Instance variables
    private double width;
    private double height;

    // 1️⃣ No-argument constructor
    public Wall() {
        this.width = 0;
        this.height = 0;
    }

    // 2️⃣ Parameterized constructor
    public Wall(double width, double height) {
        if (width < 0) {
            this.width = 0;
        } else {
            this.width = width;
        }

        if (height < 0) {
            this.height = 0;
        } else {
            this.height = height;
        }
    }

    // Getter for width
    public double getWidth() {
        return width;
    }

    // Getter for height
    public double getHeight() {
        return height;
    }

    // Setter for width
    public void setWidth(double width) {
        if (width < 0) {
            this.width = 0;
        } else {
            this.width = width;
        }
    }

    // Setter for height
    public void setHeight(double height) {
        if (height < 0) {
            this.height = 0;
        } else {
            this.height = height;
        }
    }

    // Method to calculate area
    public double getArea() {
        return width * height;
    }
}

