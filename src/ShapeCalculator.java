import java.util.Scanner;

public class ShapeCalculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double result = 0;
        double pi = Math.PI;
        double a;
        double b;
        double c;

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

        while (shape != 1 & shape != 2 & shape != 3 & shape != 4 & shape != 5 & shape != 6 & shape != 7 & shape != 8 & shape != 9 & shape != 10) {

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

        }

            if (shape == 1) {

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
                    System.out.printf("%.2fcm", result);

                } else if (calculation == 2) {

                    System.out.print("Enter the base: ");
                    a = scanner.nextDouble();

                    System.out.print("Enter the height: ");
                    b = scanner.nextDouble();

                    result = 0.5 * a * b;
                    System.out.printf("%.2fcm²", result);

                }

            } else if (shape == 2) {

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
                a = scanner.nextDouble();

                if (calculation == 1) {

                    result = 2 * pi * a;
                    System.out.printf("%.2fcm", result);

                } else {

                    result = pi * Math.pow(a, 2);
                    System.out.printf("%.2fcm²", result);

                }

            } else if (shape == 3) {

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
                a = scanner.nextDouble();

                System.out.print("Enter the width of the rectangle: ");
                b = scanner.nextDouble();

                if (calculation == 1) {

                    result = 2 * (a + b);
                    System.out.printf("%.2fcm", result);

                } else if (calculation == 2) {

                    result = a * b;
                    System.out.printf("%.2fcm²", result);

                }

            } else if (shape == 4) {

                System.out.print("""
                        Square:
                        
                        1. Perimeter
                        2. Area
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Square:
                            
                            1. Perimeter
                            2. Area
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                System.out.print("Enter a side of the square: ");
                a = scanner.nextDouble();

                if (calculation == 1) {

                    result = 4 * a;
                    System.out.printf("%.2fcm", result);

                } else {

                    result = Math.pow(a, 2);
                    System.out.printf("%.2fcm²", result);

                }

            } else if (shape == 5) {

                System.out.print("""
                        Pyramid:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Pyramid:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                if (calculation == 1) {

                    System.out.print("Enter a side of the pyramid: ");
                    a = scanner.nextDouble();

                    System.out.print("Enter a length of the pyramid: ");
                    b = scanner.nextDouble();

                    result = Math.pow(a, 2) + (2 * a * b);
                    System.out.printf("%.2fcm²", result);

                } else {

                    System.out.print("Enter a side of the pyramid: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter a height of the pyramid: ");
                    c = scanner.nextDouble();

                    result = (1 / 3) * Math.pow(a, 2) * c;
                    System.out.printf("%.2fcm³", result);

                }

            } else if (shape == 6) {

                System.out.print("""
                        Cone:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Cone:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                if (calculation == 1) {

                    System.out.print("Enter the radius of the cone: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the length of the cone: ");
                    b = scanner.nextDouble();

                    result = pi * a * (a + b);
                    System.out.printf("%.2fcm²", result);

                } else {

                    System.out.print("Enter the radius of the cone: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the height of the cone: ");
                    b = scanner.nextDouble();

                    result = (1 / 3) * pi * Math.pow(a, 2) * b;
                    System.out.printf("%.2fcm³", result);

                }

            } else if (shape == 7) {

                System.out.print("""
                        Sphere:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Sphere:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                if (calculation == 1) {

                    System.out.print("Enter the radius of the sphere: ");
                    a = scanner.nextDouble();

                    result = 4 * pi * Math.pow(a, 2);
                    System.out.printf("%.2fcm²", result);

                } else {

                    System.out.print("Enter the radius of the sphere: ");
                    a = scanner.nextDouble();

                    result = (4 / 3) * pi * Math.pow(a, 3);
                    System.out.printf("%.2fcm³", result);

                }

            } else if (shape == 8) {

                System.out.print("""
                        Rectangular prism:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Rectangular prism:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                if (calculation == 1) {

                    System.out.print("Enter the length of the rectangular prism: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the width of the rectangular prism: ");
                    b = scanner.nextDouble();
                    System.out.print("Enter the height of the rectangular prism: ");
                    c = scanner.nextDouble();

                    result = 2 * ((a * b) + (a * c) + (b * c));
                    System.out.printf("%.2fcm²", result);

                } else {

                    System.out.print("Enter the length of the rectangular prism: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the width of the rectangular prism: ");
                    b = scanner.nextDouble();
                    System.out.print("Enter the height of the rectangular prism: ");
                    c = scanner.nextDouble();

                    result = a * b * c;
                    System.out.printf("%.2fcm³", result);

                }

            } else if (shape == 9) {

                System.out.print("""
                        Cube:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Cube:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                System.out.print("Enter the side of the Cube: ");
                a = scanner.nextDouble();

                if (calculation == 1) {

                    result = 6 * Math.pow(a, 2);
                    System.out.printf("%.2fcm²", result);

                } else {

                    result = Math.pow(a, 2);
                    System.out.printf("%.2fcm³", result);

                }

            } else {

                System.out.print("""
                        Cylinder:
                        
                        1. Surface Area
                        2. Volume
                        
                        """);

                System.out.print("Select parameter: ");
                calculation = scanner.nextInt();

                while (calculation != 1 && calculation != 2) {

                    System.out.print("""
                            Cylinder:
                            
                            1. Surface Area
                            2. Volume
                            
                            """);

                    System.out.print("Select parameter: ");
                    calculation = scanner.nextInt();

                }

                if (calculation == 1) {

                    System.out.print("Enter the radius of the cylinder: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the height of the cylinder: ");
                    b = scanner.nextDouble();

                    result = 2 * pi * a * (a + b);
                    System.out.printf("%.2fcm²", result);

                } else {

                    System.out.print("Enter the radius of the cylinder: ");
                    a = scanner.nextDouble();
                    System.out.print("Enter the height of the cylinder: ");
                    b = scanner.nextDouble();

                    result = pi * Math.pow(a, 2) * b;
                    System.out.printf("%.2fcm³", result );

                }

            }

        }


}
