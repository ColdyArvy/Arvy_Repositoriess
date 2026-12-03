import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("---------------------------------------------");
        System.out.println("          M E N U   O P T I O N S            ");
        System.out.println("---------------------------------------------");
        System.out.println("[1] - Temperature Converter");
        System.out.println("[2] - Even Number Checker");
        System.out.println("[3] - Inches to Centimeter Converter");
        System.out.println("[4] - Area of a Rectangle");
        System.out.println("[5] - Add Range of Numbers");
        System.out.println("[0] - Exit");

        System.out.print("\nEnter your Choice: ");
        int isChoice = sc.nextInt();

        do {
            if (isChoice > 5) {
                System.out.println("Please try again.");
                System.out.print("Enter your choice. ");
                isChoice = sc.nextInt();
            } else {
                break;
                }
            }while (true);

            switch(isChoice) {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    double cel = sc.nextDouble();
                    double fah = MyPackage.MyClass.celsiusToFahrenheit(cel);
                    System.out.println(cel + " Celsius = " + fah + " Fahrenheit");
                    break;
                
                case 2:
                    System.out.print("Enter a Number: ");
                    int num = sc.nextInt();
                    String result = MyPackage.MyClass.isEven(num);
                    System.out.println(num + " is " + result); 
                    break;

                case 3:
                    System.out.print("Enter a length in inches: ");
                    double inch = sc.nextDouble();
                    MyPackage.MyClass.inchesToCentimeter(inch);
                    break;

                case 4:
                    System.out.print("Enter the LENGTH of a rectangle: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter the WIDTH of a rectangle: ");
                    double width = sc.nextDouble();
                    MyPackage.MyClass.areaOfRectangle(length, width);
                    break;

                case 5:
                    System.out.print("Enter Start Number: ");
                    int start = sc.nextInt();
                    System.out.print("Enter End Number: ");
                    int end = sc.nextInt();
                    int sum = MyPackage.MyClass.addRangeOfNumber(start, end);

                    System.out.println("The Sum of numbers from " + start + " to " + end + " is: " + sum);
                    break;

                    case 0:
                        System.out.println("Thank you for using us!");
                        break;

                    default:
                    System.out.println("");
            }

            sc.close();

    }
}
