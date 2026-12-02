public class OverloadedMethods {

    public static void main(String [] args) {
        //warm up
        //count and output how many times the
        //letter a appears in the word banana

        String word = "banana";
        //consecutive indices for a single character
        System.out.println(word.substring(2, 3));

        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            String current = word.substring(i, i + 1);
            System.out.println(current);

            if (current.equals("a")) {
                count++;
            }
        }
        System.out.println(count + " letter a in banana" );

        //this calls the method and it will run, but we need to
        //save/use the return value
        countHowMany("potato", "p");

        System.out.println( countHowMany("potato", "p") + " letter p in potato");

        //String methods:

        //substring(int a) - return type is string, one int parameter
        //produce the part of the string beginning at index a and going until
        //the end of the string

        //substring(int a, int b) - return type is string, two int params:
        //one for the beginning index, second for the ending index (exclusive)
        //to get the part of the string that may be in the middle

        //length() - return type is int, no parameters - produces how many
        //characters are in the string
        System.out.println(word.length());

        //indexOf(String s) - return type is int representing the starting position
        //of where the substring s first appears in the string
        //-returns -1 if s is NOT in the string
        word = "banana";
        System.out.println( word.indexOf("na") + " is where the first na appears in banana");
        System.out.println( word.indexOf("c") + " is where the first c appears in banana");

        //split(String s) - returns a String array split up by whatever the s is
        //-for ex: splitting up multiple words in a sentence separated by spaces
        String sentence = "dane stabbed his computer with a pencil";
        String [] words = sentence.split(" ");
        System.out.println(words);
        for (String s: words)
            System.out.println(s);

        //these call different versions of the max method
        //depending on how many arguments (values) you
        //pass
        System.out.println( max(3, 4) );
        System.out.println( max(3, 4, 8) );
        System.out.println( max(3.5, 4.1) );

        print("hi");
        print(5);

        //no print(double) yet
        //print(4.5);
    }

    //write a method that calculates how many times a letter
    //appears in a word
    //return type - int bc we're counting how many times and this
    //will be a whole number
    //parameters - two Strings: one for word, one for letter
    public static int countHowMany(String word, String letter) {

        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            String current = word.substring(i, i + 1);
            if (current.equals(letter)) {
                count++;
            }
        }

        //bc the method was defined with an int return, the method
        //code needs to eventually return an int value
        return count;
    }

    //Overloaded methods - you can have multiple methods with the same method name
    //as long as they have differing sets of parameters
    //ex: substring is considered overloaded bc there's one version that takes
    //one int parameter and another version that takes two int params

    public static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        //no else is necessary bc reaching a return statement
        //will stop the rest of the method code from running
        return b;
    }

    //invalid bc this also has two int params
    //and if you call the method from main as max(4, 5)
    //java wouldn't know which method to call
//    public static int max(int c, int d) {
//        return 0;
//    }

    public static int max(int c, int d, int e) {
        if (c > d && c > e )
            return c;
        if (d > e && d > c)
            return d;
        return e;
    }

    //the quantity of params CAN stay say the same as
    //a different version if you change the data type
    //-when you call the method, java will look at the
    //data type of the values you pass to determine
    //which version of the method to use
    public static double max(double a, double b) {
        if (a > b) {
            return a;
        }
        //no else is necessary bc reaching a return statement
        //will stop the rest of the method code from running
        return b;
    }

    public static int max(int a, int b, int c, int d) {
        //can call other versions of the overloaded method
        //-first check the max of a, b, c
        //then compare that to d
        if (max(a, b, c) > d)
            return max(a, b, c);
        else return d;

        //same:
        //return max(  max(a, b, c) , d  );
    }

    //overload print() so that you can pass in multiple data types
    //without needing to worry about appending to a string
    public static void print(String s) {
        System.out.println(s);
    }

    public static void print(int s) {
        System.out.println(s);
    }
}
