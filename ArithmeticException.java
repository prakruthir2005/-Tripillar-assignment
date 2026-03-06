package TripillarAssignment2.Module5;

import java.io.IOException;

public class ArithmeticException {
    public static void main(String[] args) throws IOException {
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}
