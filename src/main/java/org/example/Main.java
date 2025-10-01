package org.example;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0, "red", true);
        Rectangle rectangle = new Rectangle(4.0, 6.0, "blue", false);

        System.out.println("=== Circle ===");
        System.out.println("Radius = " + circle.getRadius());
        System.out.println("Area = " + circle.getArea());
        System.out.println("Perimeter = " + circle.getPerimeter());
        System.out.println("Diameter = " + circle.getDiameter());
        System.out.println(circle.toString());
        System.out.println();

        System.out.println("=== Rectangle ===");
        System.out.println("Width = " + rectangle.getWidth());
        System.out.println("Height = " + rectangle.getHeight());
        System.out.println("Area = " + rectangle.getArea());
        System.out.println("Perimeter = " + rectangle.getPerimeter());
        System.out.println(rectangle.toString());

        System.out.println(" ▬▬▬.◙.▬▬▬");
        System.out.println("   ═▂▄▄▓▄▄▂");
        System.out.println(" ◢◤ █▀▀████▄▄▄▄◢◤");
        System.out.println(" █▄ █ー ███▀▀▀▀▀▀▀╬");
        System.out.println("  ◥█████◤");
        System.out.println("  ══╩══╩══");
        System.out.println(" ▬▬▬.◙.▬▬▬");
        System.out.println("   ═▂▄▄▓▄▄▂");
        System.out.println(" ◢◤ █▀▀████▄▄▄▄◢◤");
        System.out.println(" █▄ █ー ███▀▀▀▀▀▀▀╬");
        System.out.println("  ◥█████◤");
        System.out.println("  ══╩══╩══");
        System.out.println(" ▬▬▬.◙.▬▬▬");
        System.out.println("   ═▂▄▄▓▄▄▂");
        System.out.println(" ◢◤ █▀▀████▄▄▄▄◢◤");
        System.out.println(" █▄ █ー ███▀▀▀▀▀▀▀╬");
        System.out.println("  ◥█████◤");
        System.out.println("  ══╩══╩══");

    }
}
