//  Compare Doubles Within Precision

//  Write a function that takes two `double` values and a tolerance,
//  and returns true if they differ by less than the tolerance.

public class Main {
    public static boolean compareDoubles(double a, double b, double tolerance) {
        return Math.abs(a - b) < tolerance;
    }

    public static void main(String[] args) {
        boolean answer = compareDoubles(3.0, 3.4, 0.5);
        System.out.println(answer);
    }
}

