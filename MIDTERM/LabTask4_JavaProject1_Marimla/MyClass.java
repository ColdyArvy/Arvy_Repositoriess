package MyPackage;

public class MyClass {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    public static String isEven(int num) {
        if (num % 2 == 0) {
            return "Even";
        }else{
            return "Odd";
        }
    }

    public static void inchesToCentimeter(double inch) {
        double centimeter = inch * 2.4;
        System.out.println(inch + " inches = " + centimeter + " cm");
    }

    public static void areaOfRectangle(double leng, double width) {
        double A = leng * width;
        System.out.println("The Area of the Rectangle: " + A);
    }

    public static int addRangeOfNumber(int start, int end) {
        if (start > end) {
            return 0;
        }
        return start + addRangeOfNumber(start + 1, end);
    }
}
