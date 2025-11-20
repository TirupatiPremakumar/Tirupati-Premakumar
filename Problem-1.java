import java.util.Scanner;

class Calculator {
    private double a;
    private double b;

    public Calculator(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double add() { return a + b; }
    public double subtract() { return a - b; }
    public double multiply() { return a * b; }
    public double divide() {
        if (b == 0) throw new ArithmeticException("undefined");
        return a / b;
    }
}

 class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter value for a: ");
            double a = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Enter value for b: ");
            double b = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Enter operation (add / + | subtract / - | multiply / * | divide / /): ");
            String op = sc.nextLine().trim().toLowerCase();

            Calculator calc = new Calculator(a, b);
            double result;

            switch (op) {
                case "add":
                case "+":
                    result = calc.add();
                    break;
                case "subtract":
                case "-":
                    result = calc.subtract();
                    break;
                case "multiply":
                case "*":
                    result = calc.multiply();
                    break;
                case "divide":
                case "/":
                    result = calc.divide();
                    break;
                default:
                    System.out.println("Unknown operation.");
                    sc.close();
                    return;
            }

            System.out.println("Result: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
