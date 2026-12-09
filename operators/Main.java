package operators;

public class Main {
    public static void main(String[] args) {
        System.out.println("============ Arithmetic Operators ============");

        int a = 10;
        int b = 3;

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        System.out.println("============ Comparison operators ============");

        int age = 25;

        System.out.println(age == 25); // true
        System.out.println(age != 25); // fale
        System.out.println(age > 18); // true
        System.out.println(age < 18); // false

        System.out.println("============ Logical operators ============");

        int age1 = 20;
        boolean hasAccount = true;
        boolean canLogin = age1 >= 18 && hasAccount;
        System.out.println(canLogin);

        System.out.println("============ Assignment operators ============");

        int number = 10;
        number += 5; // number = number + 5
        number -= 2; // number = number - 2
        number *= 2; // number = number * 2
        number /= 2; // number = number / 2

        System.out.println(number);

        System.out.println("============ Increment and decrement ============");

        int count = 5;

        // count++; // 6
        count--; // 5

        System.out.println(count);
    }
}
