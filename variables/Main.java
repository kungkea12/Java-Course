package variables;

public class Main {
    public static void main(String[] args) {
        
        // Primitive type
        int age = 25, number = 100;
        long customerId = 12345678L;
        double price = 99.99, pro_price = 99.99;
        double result = number;
        int result1 = (int) pro_price;
        float discount = 5.5f;
        char grade = 'A';
        boolean isActive = true;

        // Reference type
        String customerNmae = "David";
        
        System.out.println("Customer: "+ customerNmae);
        System.out.println("Age: " + age);
        System.out.println("Customer ID:" + customerId);
        System.out.println("Price: " + price);
        System.out.println("Result: " + result);
        System.out.println("Result1: "+ result1);
        System.out.println("Discount: " + discount);
        System.out.println("Grade: " + grade);
        System.out.println("Active: " + isActive);
    }
}
