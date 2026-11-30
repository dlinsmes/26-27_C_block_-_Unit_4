public class Methods {
    public static void main (String [] args) {

        //write code that will calculate the sum of values
        //between 2 numbers
        //ex: 4 and 8 --> 4 + 5 + 6 + 7 + 8
        int small = 4;
        int big = 8;

        int sum = 0;
        for (int i = small; i <= big; i++) {
            sum += i;
        }
        System.out.println("sum of values between " + small
        + " and " + big + " is " + sum);

        //Methods (functions) let you define (write) code once
        //and then reuse it multiple times throughout your program
        //-when you want to use the defined method code, you just need to
        //call (use) the method by its name to trigger its code to run

        //the sumBtwn method was defined to accept two int parameters
        //so when we call it, we need to provide two int arguments (values)\

        //for methods that return a value, if you don't save the returned value or print it out,
        //it won't output on its own and it gets thrown away
        //but the method code DOES run
        sumBtwn(1, 10);

        //save the return value to a variable first, then print it
        int s = sumBtwn(20, 30);
        System.out.println(s);

        //or you can directly print a method call
        System.out.println( sumBtwn(90, 100)  );

        //the method call can be treated as if it's an int
        //value or variable

        int twoSums = sumBtwn(1, 5) + sumBtwn(20, 25);
        System.out.println(twoSums);

        //invalid method calls:

        //two params defined but only one arg passed
        //sumBtwn(7);

        //too many arguments
//        sumBtwn(1, 2, 3);

        // data type of the arguments doesn't
        // match what's defined (int)
//        sumBtwn(2.0, 4.9);

        //valid method call but 20 gets used as small and
        //10 as big, so the loop in the method won't run
        //and the final sum is just 0
        System.out.println(  sumBtwn(20, 10)  );


        //this will run the method code but nothing gets output or saved
        flipCoin();

        System.out.println(flipCoin());

        print("hi");

        //can pass method calls to other methods
        print( flipCoin() );

        //print only accepts a String input so an int doesn't work
        //print( sumBtwn(10, 20) );

        //easy workaround: append to an empty string
        print("" + sumBtwn(10, 20));


        printFactorial(5);

        //void methods do NOT produce a value that can be
        //saved or printed
        //System.out.println( printFactorial(10) );
    }

    //for now, all method definitions will start with public static
    //int is the return type - the method code will produce an
    //int value for use by where the method gets called (used)
    //-void is used when the method doesn't produce a return value
    // (like in main)
    //sumBtwn() is the method name
    //small and big are two parameters - input variables where
    //you need to define the type like declaring a variable
    //-the values for the parameters come from when the method
    //gets called
    public static int sumBtwn(int small, int big) {
        //-treat the parameters as if they're variables that
        //already have assigned values
        int sum = 0;
        for (int i = small; i <= big; i++) {
            sum += i;
        }

        //this is the value that's produced by the method
        //-without this line, the method will be red bc it's
        //expecting an int to be returned - as defined in the
        //method header
        return sum;
    }

    //flipCoin() will produce heads or tails --> String return type
    //parameters aren't always necessary and you can write
    //methods with no params
    public static String flipCoin() {
        //you can have multiple return statements in the same
        //method
        //-once a return statement is reached, the method will
        //stop running

        if (Math.random() > .5) {
            return "heads";
        }
        //when you only have two outcomes, you don't need
        //an else statement bc if heads is returned, the
        //method will stop there
        return "tails";

        //this is red bc java knows any code after a return
        //is never reached
        //System.out.println("fdsafgads");
    }

    public static void print(String s) {
        //void methods should NOT return a value
        //return 0;
        System.out.println(s);
    }

    public static void printFactorial(int n) {
        int p = 1;
        for (int i = 1; i <= n; i++) {
            p *= i;
        }

        //the void method doesn't want a return value
        //return p;

        //can call methods inside other methods
        print(p + "");
    }
}
