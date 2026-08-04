import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean state = false;

        System.out.println("-".repeat(50));
        System.out.println("THIS IS AMAZING CALCULATOR!");
        System.out.println("WELCOME BRUH!");
        System.out.println("-".repeat(50));
        System.out.println("Enter the first number: \n");
        Integer num1 = scanner.nextInt();
        System.out.println("Enter the operator: \n");
        String op = scanner.next();
        System.out.println("Enter the  second number: \n");
        Integer num2 = scanner.nextInt();
        while (num2 == 0 && op.equals("/")){
            System.out.println("ZERO MAKES SINGULARIY!");
            num2 = scanner.nextInt();
        }

        switch (op){
            case "+":
                System.out.println(num1+num2);
                break;
            case "-":
                System.out.println(num1-num2);
                break;
            case "*":
                System.out.println(num1*num2);
                break;
            case "/":
                    System.out.println(num1/num2);
                    break;

        }

        Calculator calculator = new Calculator(num1, num2, op);


scanner.close();

    }
}