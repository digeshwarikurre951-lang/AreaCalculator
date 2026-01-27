package com.areaCalciapp;

import java.util.*;
import com.twoD.*;
import com.threeD.*;

public class AreaCalciApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter shape type (2D / 3D): ");
        String type = sc.nextLine();

        switch (type.toUpperCase()) {
            case "2D":
                handle2D(sc);
                break;

            case "3D":
                handle3D(sc);
                break;

            default:
                System.out.println("Invalid shape type!");
        }

        sc.close();
    }

    // ---------- STATIC METHOD FOR 2D ----------
    static void handle2D(Scanner sc) {
    	System.out.println("[circle, ellipse, kite, parallelogram, rectangle, regular polygon, rhombus, square, trapezoid, triangle]" );
        System.out.print("Select 2D shape : ");
        String shape = sc.nextLine();

        switch (shape.toUpperCase()) {
            case "CIRCLE":
                System.out.print("Enter radius: ");
                int r = sc.nextInt();

                Circle c = new Circle(r);
                System.out.println("Area of Circle = " + c.findarea());
                break;
            case "ELLIPSE":
            	System.out.print("Enter semi-major axis :");
            	int a = sc.nextInt();
            	
            	System.out.print("Eneter semi-minor axis :");
            	int b = sc.nextInt();
            	
            	Ellipse e = new Ellipse(a,b);
            	System.out.println("Area of Ellipse = " + e.findarea());
            	break;
            case "KITE":
            	System.out.print("Enter Diagonal 1 :");
            	int d1 = sc.nextInt();
            	System.out.print("Enter Diagonal 2 :");
            	int d2 = sc.nextInt();
            	
            	Kite k =  new Kite(d1,d2);
            	System.out.println("Area of Kite = " + k.findarea());
            	break;
            case "PARALLELOGRAM":
            	System.out.print("Enter base :");
            	int base1 = sc.nextInt();
            	System.out.print("Enter height :");
            	int height1 = sc.nextInt();
            	
            	Parallelogram p = new Parallelogram(base1,height1);
            	System.out.println("Area of Parallelogram = " + p.findarea());
            	break;
            case "RECTANGLE":
            	System.out.print("Enter length :");
            	int length = sc.nextInt();
            	System.out.print("Enter breadth :");
            	int breadth = sc.nextInt();
            	
            	Rectangle r1 = new Rectangle(length,breadth);
            	System.out.println("Area of Rectangle = " + r1.findarea());
            	break;
            case "REGULARPOLYGON":
            	System.out.println("Enter perimeter :");
            	int perimeter =  sc.nextInt();
            	
            	System.out.println("Enter apothem :");
            	int apothem =  sc.nextInt();
            	
            	RegularPolygon rp = new RegularPolygon(perimeter,apothem);
            	System.out.println("Area of Regular Polygon = " + rp.findarea());
            	break;
            	
            case "RHOMBUS":
            	System.out.print("Enter diagonal 1 :");
            	int d3 = sc.nextInt();
            	System.out.print("Enter diagonal 2 :");
            	int d4 = sc.nextInt();
            	
            	Rhombus rh = new Rhombus(d3,d4);
            	System.out.println("Area of Rectangle = " + rh.findarea());
            	break;
            	
            case "SQUARE":
            	System.out.print("Enter side :");
            	int side = sc.nextInt();
            	
            	Square sq = new Square(side);
            	System.out.println("Area of Square = " + sq.findarea());
            	break;
            	
            case "TRAPEZOID":
            	System.out.print("Enter Parallel side 1 ");
            	int a1 = sc.nextInt();
            	System.out.print("Enter Parallel side 2 ");
            	int b1 = sc.nextInt();
            	System.out.print("Enter height : ");
            	int h1 = sc.nextInt();
                
            	Trapezoid t = new Trapezoid(a1,b1,h1);
            	System.out.println("Area of Trapezoid = " + t.findarea());
            	break;
            	
            case "TRIANGLE":
            	System.out.print("Enter base : ");
            	int base = sc.nextInt();
            	System.out.print("Enter height : ");
            	int height = sc.nextInt();
            	Triangle tr = new Triangle(base,height);
            	System.out.println("Area of Triangle = " + tr.findarea());
            	break;

            default:
                System.out.println("Invalid 2D shape!");
        }
    }

    // ---------- STATIC METHOD FOR 3D ----------
    static void handle3D(Scanner sc) {
    	
    	System.out.println("[cone, cube, cuboid, cylinder, ellipsoid, hemisphere, pyramid, sphere, torus ]");

        System.out.print("Select 3D shape : ");
        String shape = sc.nextLine();

        switch (shape.toUpperCase()) {
            case "CONE":
                System.out.print("Enter radius: ");
                int r = sc.nextInt();

                System.out.print("Enter slant height: ");
                int l = sc.nextInt();

                Cone cone = new Cone(r, l);
                System.out.println("Surface Area of Cone = " + cone.findSurfacearea());
                break;
                
            case "CUBE":
                System.out.print("Enter side: ");
                int a = sc.nextInt();


                Cube cube = new Cube(a);
                System.out.println("Surface Area of Cube = " + cube.findSurfacearea());
                break;
            case "CUBOID":
                System.out.print("Enter length: ");
                int l1 = sc.nextInt();
                System.out.print("Enter breadth: ");
                int b = sc.nextInt();
                System.out.print("Enter height: ");
                int h = sc.nextInt();
                Cuboid cuboid = new Cuboid(l1,b,h);
                System.out.println("Surface Area of Cuboid = " + cuboid.findSurfacearea());
                break;
                
            case "CYLINDER":
                System.out.print("Enter radius: ");
                int r1 = sc.nextInt();
                System.out.print("Enter height: ");
                int h1 = sc.nextInt();
                Cylinder cylinder = new Cylinder(r1,h1);
                System.out.println("Surface Area of Cylinder = " + cylinder.findSurfacearea());
                break;
                
            case "ELLIPSOID":
                System.out.print("Enter semi axes 1: ");
                int a2 = sc.nextInt();
                System.out.print("Enter semi axes 2: ");
                int b2 = sc.nextInt();
                System.out.print("Enter semi axes 3: ");
                int c2 = sc.nextInt();
                Ellipsoid ellipsoid = new Ellipsoid(a2,b2,c2);
                System.out.println("Surface Area of Ellipsoid = " + ellipsoid.findSurfacearea());
                break;
                
            case "HEMISPHERE":
                System.out.print("Enter radius: ");
                int r2 = sc.nextInt();
                Hemisphere hemisphere = new Hemisphere(r2);
                System.out.println("Surface Area of Hemisphere = " + hemisphere.findSurfacearea());
                break;
                
            case "SPHERE":
                System.out.print("Enter radius: ");
                int r3 = sc.nextInt();
                Sphere sphere = new Sphere(r3);
                System.out.println("Surface Area of Sphere = " + sphere.findSurfacearea());
                break;
                
            case "TORUS":
                System.out.print("Enter major radius: ");
                int R = sc.nextInt();
                System.out.print("Enter minor radius: ");
                int r4 = sc.nextInt();
                Torus torus = new Torus(R,r4);
                System.out.println("Surface Area of torus = " + torus.findSurfacearea());
                break;
                
            case "PYRAMID" :
            	System.out.print("Enter value of b :");
            	double b3 = sc.nextDouble();
            	System.out.print("Enter value of h :");
            	double l3 = sc.nextDouble();
            	Pyramid pyramid = new Pyramid(b3,l3);
            	System.out.println("Surface Area of Pyramid = " + pyramid.findSurfacearea());
         
            default:
                System.out.println("Invalid 3D shape!");
        }
    }
}
