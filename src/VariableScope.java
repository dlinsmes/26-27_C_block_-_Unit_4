public class VariableScope {

    public static void main(String [] args) {
        int [] n = {5, 1, 9, 2, -4, 1, 8, 12, -7};
        sort(n);
        System.out.println(n);

        for (int num: n)
            System.out.print(num + " ");
        System.out.println();

        //indexOf() gives the starting index of the first
        //occurrence of the substring, -1 if it doesn't exist
        System.out.println( "samantha".indexOf("ma") );
        System.out.println( "samantha".indexOf("e") );

        String sentence = "dane stabbed his computer somewhat violently and it broke";
        String [] words = sentence.split(" ");
        for (String s: words)
            System.out.println(s);

        //the string method compareTo(string) returns an int to help you alphabetize
        //two strings
        //-the result is negative when left to right, the two strings are already in order
        //-positive when left to right, the two strings are out of order
        //-zero when the two strings are the same
        String w1 = "apple";
        String w2 = "banana";

        System.out.println("apple compared to banana: " + w1.compareTo(w2));
        System.out.println("banana compared to apple: " + w2.compareTo(w1));
        System.out.println("apple compared to apple: " + w1.compareTo("apple"));

        //the actual numerical value doesn't matter - just look at the sign of pos, neg or zero
        String w3 = "analyze";
        System.out.println("apple compared to analyze: " + w1.compareTo(w3));

        //NOT TESTED - all uppercase letters are considered to come before all lowercase letters
        //so Zebra would be considered alphabetically first compared to apple
        String w4 = "Zebra";

        //call the overloaded sort method that takes a string array
        sort(words);
        for (String s: words)
            System.out.println(s);

        //variable scope - these variables only exist within main()
        //so other methods can have variables/parameters with the same name
        //but they would be treated separately from these variables in main
        int a = 2;
        double b = -9.4;
        boolean c = true;
        String d = "tree";
        System.out.println(a + " " + b + " " + c + " " + d);
        blah(a, b, c, d);
        //primitive data types (int, double, boolean, String) can get passed
        //into methods, but those methods get a separate copy from the original values
        //-if the method tries to change any of those values, those changes will NOT
        //affect the original values where the variables were declared
        System.out.println(a + " " + b + " " + c + " " + d);

        //DIFFERENT FOR ARRAYS - they DO get changed if you pass an array into a method
        //and the method changes the array
        System.out.println(n[0] + " before blah");
        blah2(n);
        System.out.println(n[0] + " after blah");

    }

    public static void blah(int a, double b, boolean c, String d) {
        a = 9;
        b = 23.4;
        c = false;
        d = "dinosaur";
    }

    public static void blah2(int [] nums) {
        nums[0] = 100;
    }


    //write selection sort as a method for an int array
    //(for each position,
    // find the smallest value to the right and swap
    // into that position)
    public static void sort(int [] nums) {
        for (int i = 0; i < nums.length; i++) {
            int smallestI = i;
            for (int j = i+1; j < nums.length; j++) {
                if (nums[j] < nums[smallestI]) {
                    smallestI = j;
                }
            }
            //swap the values at i and smallestI
            int temp = nums[i];
            nums[i] = nums[smallestI];
            nums[smallestI] = temp;
        }
    }


    //overload the sort() method to use a String array
    //-use the compareTo method to alphabetize the String array
    public static void sort(String [] words) {
        for (int i = 0; i < words.length; i++) {
            int smallestI = i;
            for (int j = i+1; j < words.length; j++) {
                if (words[j].compareTo(words[smallestI]) < 0 ) {
                    smallestI = j;
                }
            }
            //swap the values at i and smallestI
            String temp = words[i];
            words[i] = words[smallestI];
            words[smallestI] = temp;
        }
    }
}
