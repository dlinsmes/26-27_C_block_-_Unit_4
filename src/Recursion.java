public class Recursion {

    public static void main(String [] args) {

        System.out.println(exponent(2, 3));

        System.out.println(exponent(12, 0));

        System.out.println(exponent(2, 10));

        //infinitely recursive
        //hi();

        System.out.println("2^0: " + expRecursive(2, 0));
        System.out.println("2^1: " + expRecursive(2, 1)); //this will evaluate as 2 * 2^0
        System.out.println("2^2: " + expRecursive(2, 2)); //this will evaluate as 2 * 2^1
        System.out.println("2^10: " + expRecursive(2, 10)); //this will evaluate as 2 * 2^9


        countDown(9); //countDown(9) will print 9, then call countDown(8) ... until the base case of 1 is reached


        System.out.println("count up:");
        countUp(10);

        System.out.println("fib recursive:");

        //recursive methods can be slower
        // -each recursive call to fibR requires 2 other calls to fibR to finish
        for (int i = 1; i <= 50; i++) {
            System.out.print(fibR(i) + " ");
        }

        System.out.println();
        System.out.println("fib loop:");
        for (int i = 1; i <= 50; i++) {
            System.out.print(fibL(i) + " ");
        }

        //some values negative because of range of int min and max
    }

    //a method CAN call itself, but if you're not careful, this will
    //use up all your computer's resources and crash - essentially similar
    //to an infinite loop
    public static void hi () {
        System.out.println("hi");
        hi();
    }

    public static int exponent(int base, int pow) {
        //loop multiplying base times itself pow times
        int p = 1;
        for (int i = 0; i < pow; i++) {
            p = p * base;
        }
        return p;
    }

    //recursive methods - methods that call themselves
    //-IMPORTANT - eventually the recursive calls need to stop
    //(like how loops need to stop, otherwise they're infinite)
    // 2^3 = 2 * 2 * 2
    //     = 2 * 2^2
    // 2^2 = 2 * 2^1
    // 2^1 = 2 * 2^0
    // 2^0 = 1

    //for recursive methods, you need to distinguish
    //the base case and the recursive case
    //-the base case is the simplest form of the problem
    //(for exponents, it's when the power is 0 bc
    //anything raised to the 0th power is 1
    //-the recursive case is any case that's more complex than the base case
    //that works by completing one small portion of the problem and making a
    //method call to itself that slightly reduces the larger problem
    //and works toward the base case

    //ex: expR(2, 4) will evaluate as
    //    2 * expR(2, 3)
    //        = 2 * expR(2, 2)
    //              = 2 * expR(2, 1)
    //                    = 2 * expR(2, 0)
    //                          = 1
    public static int expRecursive(int base, int pow) {
        //base case - any base raised to the 0th is 1
        if (pow == 0) {
            return 1;
        }
        //recursive case - when pow is any number that isn't 0
        //ex: 2^5 = 2 * 2^4
        else {
            //change the argument for the recursive call so that
            //it will eventually meet the base case so that pow is 0, which returns 1
            return base * expRecursive(base, pow-1);
        }
    }

    //on tests - you never need to write recursive methods for FRQs bc recursive methods
    //can always be written with a loop instead
    //-need to be able to interpret provided code for MC

    //print numbers in sequence decrementing from n down to 1
    public static void countDown(int n) {
        //base case is 1 bc no matter what n is, eventually 1 always needs to be printed
        if (n == 1)
            System.out.println(1);
        //recursive case - any number greater than 1
        else {
            System.out.println(n);
            countDown(n-1);
        }
    }

    public static void countUp(int n) {
        if (n == 1)
            System.out.println(1);
        else {
            //order switched from countDown;
            //if you initially call countUp(3), then countUp(2) needs to run and finish
            //BEFORE 3 gets printed
            //1 is the first number printed bc no other recursive calls can finish until
            //the base case is reached first
            countUp(n-1);
            System.out.println(n);
        }
    }

    //-there are occasions where writing methods recursively is easier than
    //writing the equivalent code using loops

    //fibonacci numbers:
    // 1 1 2 3 5 8 13
    //the first two numbers in the sequence are 1 and 1
    //then any following term is the sum of the previous 2 terms
    // f(1) = 1
    // f(2) = 1
    // f(3) = f(1) + f(2)
    // f(n) = f(n-1) + f(n-2)

    //return the nth value in the fibonacci sequence
    public static int fibR(int n) {

        //base cases - n = 1 or n = 2
        if (n == 1 || n == 2) {
            return 1;
        }
        //for any other case, return the sum of the prev 2 terms
        else
            return fibR(n-1) + fibR(n-2);
    }

    //sometimes recursive methods are easier to write and understand than the loop equivalent
    //-write an equivalent method that doesn't use recursion and uses a loop instead
    public static int fibL(int n) {
        int prev2 = 0;
        int prev1 = 0;
        int current = 1;
        for (int i = 2; i <= n; i++) {
            prev2 = prev1;
            prev1 = current;
            current = prev2 + prev1;
        }
        return current;
    }
}
