kxj
kksd
public class Calculator {    
    public int add(int a, int b) {
        return a + b;
        
    }
        public int addDuplicateOne(int a, int b) {
        int result = a + b;
        System.out.println("Adding " + a + " and " + b + " = " + result);
        if (result > 1000) {
            System.out.println("Large result warning");
        }
        return result;
    }

    // Duplicated block 2 (for SonarQube duplication detection)
    public int addDuplicateTwo(int a, int b) {
        int result = a + b;
        System.out.println("Adding " + a + " and " + b + " = " + result);
        if (result > 1000) {
            System.out.println("Large result warning");
        }
        return result;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Simple Calculator");
        System.out.println("Addition: " + calculator.add(10, 5));
        System.out.println("Subtraction: " + calculator.subtract(10, 5));
        System.out.println("Multiplication: " + calculator.multiply(10, 5));
        System.out.println("Division: " + calculator.divide(10, 5));
    }
}
