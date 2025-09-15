package LB_01;

import java.util.Scanner;

public class Q05 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter inner radius (ri): ");
            double ri = input.nextDouble();
            System.out.print("Enter outer radius (ro): ");
            double ro = input.nextDouble();

            Circle innerCircle = new Circle(ri);
            Circle outerCircle = new Circle(ro);

            double areaInner = innerCircle.computeArea();
            double areaOuter = outerCircle.computeArea();
            double shadedArea = areaOuter - areaInner;

            double innercircum = innerCircle.computeCircumference();
            double outercircum = outerCircle.computeCircumference();

            System.out.println("Area of circular region : " + shadedArea);
            System.out.println("Circumference of inner circule : " + innercircum);
            System.out.println("Circumference of inner circule : " + outercircum);
        }
    }

