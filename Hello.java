public class Hello {

    public static void main(String[] args) {
        // Simple console output
        System.out.println("Hello, Smart Git!");

        // Basic variables
        String user = "Developer";
        int number1 = 15;
        int number2 = 27;

        // Calling a custom method
        int result = addNumbers(number1, number2);

        // Printing the calculated result
        System.out.println("Welcome, " + user + "!");
        System.out.println("The sum of " + number1 + " and " + number2 + " is: " + result);
    }

    // A simple helper method
    public static int addNumbers(int a, int b) {
        return a + b;
    }
}