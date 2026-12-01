//# 2. create a program that calculates the perimeter (only for 2d shapes), area (surface area for 3d shapes) or volume
// (only for 3d shapes) of a specified shape based on the provided dimensions
//# the result should be 0 for shapes that don't have the specified parameter and for shapes that aren't calculated by the code
//
//# consider these shapes
//
//# - triangle
//# - circle
//# - rectangle
//# - square
//# - pyramid
//# - cone
//# - sphere
//# - rectangular prism
//# - cube
//# - cylinder
//
//# for squares and cubes you only need to specify a single dimension (width, length or height, choose one) for any specified parameter
//
//# EXAMPLE
//
//# Input:
//        # ------
//        # shape = "rectangular prism"
//        # parameter = "volume"
//        # dimensions = { "length": 13, "width": 9, "height": 5 }
//
//        # Expected Output:
//        # ----------------
//        # volume = 585







//Square:
//P = 4s
//A = s²

//pyramid:
//SA = s² + 2sl
//V = 1/3 s²h

//Cone:
//SA = πr(r + l)
//V = 1/3 πr²h

//sphere:
//SA = 4πr²
//V = 4/3 πr³

//Rectangular prism:
//SA = 2(lw + lh + wh)
//V = lwh

//Cube:
//SA = 6s²
//V = s²

//Cylinder:
//SA = 2πr(r + h)
//V = πr²h

import java.util.Scanner;

public class ShapeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double result = 0;
        double pi = Math.PI;
        double r;
        int shape;
        int calculation;

        System.out.printf("""
                1. Triangle
                2. Circle
                3. Rectangle
                4. Square
                5. Pyramid
                6. Cone
                7. Sphere
                8. Rectangular prism
                9. Cube
                10. Cylinder
                
                """);

        System.out.print("Select an option: ");
        shape = scanner.nextInt();

        if (shape == 1) {

            double a;
            double b;
            double c;

            System.out.print("""
                    Triangle:
                    
                    1. Perimeter
                    2. Area
                    
                    """);

            System.out.print("Select parameter: ");
            calculation = scanner.nextInt();

            while (calculation != 1 && calculation != 2) {

                System.out.print("""
                    Triangle:
                    
                    1. Perimeter
                    2. Area
                    
                    """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

            }

            if (calculation == 1) {

                System.out.print("Enter side a: ");
                a = scanner.nextDouble();

                System.out.print("Enter side b: ");
                b = scanner.nextDouble();

                System.out.print("Enter side c: ");
                c = scanner.nextDouble();

                result = a + b + c;

            } else if (calculation == 2) {

                System.out.print("Enter the base: ");
                a = scanner.nextDouble();

                System.out.print("Enter the height: ");
                b = scanner.nextDouble();

                result = 0.5 * a * b;

            }

        } else if (shape == 2) {
                //Circle:
                //P = 2 π r
                //A = π r²

            System.out.print("""
                    Circle:
                    
                    1. Perimeter
                    2. Area
                    
                    """);

            System.out.print("Select parameter: ");
            calculation = scanner.nextInt();

            while (calculation != 1 && calculation != 2) {

                System.out.print("""
                        Circle:
                        
                        1. Perimeter
                        2. Area
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

            }

            System.out.print("Enter the radius of the circle: ");
            r = scanner.nextDouble();

            if (calculation == 1) {

                result = 2 * pi * r;

            } else {

                result = pi * Math.pow(r, 2);

            }

        } else if (shape == 3) {

            //Rectangle:
            //P = 2(l + w)
            //A = l * w
            double l;
            double w;

            System.out.print("""
                    Rectangle:
                    
                    1. Perimeter
                    2. Area
                    
                    """);

            System.out.print("Select parameter: ");
            calculation = scanner.nextInt();

            while (calculation != 1 && calculation != 2) {

                System.out.print("""
                        Rectangle:
                        
                        1. Perimeter
                        2. Area
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

            }

            System.out.print("Enter the length of the rectangle: ");
            l = scanner.nextDouble();

            System.out.print("Enter the width of the rectangle: ");
            w = scanner.nextDouble();

            if (calculation == 1) {

                result = 2 * (l + w);

            } else if (calculation == 2) {

                result = l * w;

            }

        }

        System.out.println(result);
        scanner.close();

    }

}
