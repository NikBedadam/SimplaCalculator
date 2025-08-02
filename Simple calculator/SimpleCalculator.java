import java.util.Scanner;

public class SimpleCalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        do{
            System.out.println("\n--Simple Calculator--");
            System.out.println("Choose an operation");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Exit ");
            System.out.println("Enter your choice (1-5)");
            int option = sc.nextInt();

            if(option == 5){
                System.out.println("Exiting calculator. Goodbye");
                break;
            }

            System.out.println("Enter first number");
            double num1 = sc.nextDouble();

            System.out.println("Enter second number");
            double num2 = sc.nextDouble();

            switch (option) {
                case 1:
                    System.out.println("Result:" + (num1 + num2));
                    break;
                case 2:
                    System.out.println("Result:" + (num1 - num2));
                    break;
                case 3:
                    System.out.println("Result:" + (num1 * num2));
                    break;
                case 4:
                    if(num2 == 0){
                        System.out.println("Error: Division by zero!");
                    } else{
                        System.out.println("Result:" + (num1 / num2));
                    }
                    break;
            
                default:
                     System.out.println("Invalid choice. Please select 1-5");
                    break;
            }

        } while(true);
        sc.close();
    }

}