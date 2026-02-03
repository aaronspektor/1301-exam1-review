public class CodeReadingAnswers {

    public static void main(String[] args) {

        /*
         * Module 1, Inputs / Outputs:
         *
         *
         * Q1: What is printed?
         * int a = 7;
         * double b = 2;
         * System.out.println(a / b);
         * 
         * Answer:
         * int a is being saved to 7, double b is being saved to a double 2, so it turns
         * into 2.0
         * When we do a / b, since b is a double, the result will be a double division
         * So 7 / 2.0 = 3.5, so it prints 3.5
         * 
         * Q2: What is printed?
         * String s = "3";
         * System.out.println(n + 4);
         * 
         * Answer:
         * String s is being saved to "3", this isn't a number, it's the text 3 since
         * it's in quotes
         * When you add a string to a number, it concatenates (combines) them together
         * as text
         * So this isn't adding 3 + 4, it's combining "3" + "4"
         * Therefore, this prints "34"
         *
         * Q3: What is printed?
         * String name = "Ada";
         * System.out.println("Hi " + name + 1);
         * 
         * Answer:
         * String name is being saved to "Ada"
         * When you add a string to another string or a number, it concatenates
         * (combines) them together as text
         * So "Hi " + name + 1 becomes "Hi " + "Ada" + "1"
         * Therefore, this prints "Hi Ada1"
         * 
         */

        // I'll run the code for you guys to verify correctness

        System.out.println("Module 1, Inputs / Outputs:");

        // Q1
        System.out.print("Q1: ");
        int a = 7;
        double b = 2;
        System.out.println(a / b); // 3.5

        // Q2
        System.out.print("Q2: ");
        String s = "3";
        System.out.println(s + 4); // "34"

        // Q3
        System.out.print("Q3: ");
        String name = "Ada";
        System.out.println("Hi " + name + 1); // "Hi Ada1"

        /*
         * Module 2, Choice and Iteration:
         *
         * Q1: What is printed?
         * int x = 3;
         * if (x > 3){
         * System.out.print("A");
         * }
         * else if (x == 3){
         * System.out.print("B");
         * }
         * else{
         * System.out.print("C");
         * }
         * 
         * Answer:
         * We create the x variable with the value of int 3
         * We check if x > 3, which is false since 3 is not greater than 3
         * We then check else if x == 3, which is true since 3 is equal to 3
         * Therefore, we execute System.out.print("B");
         * So this prints "B"
         * 
         * 
         * Q2: What is printed?
         * int sum = 0;
         * for (int i = 1; i <= 4; i++) {
         * sum += i;
         * }
         * System.out.println(sum);
         * 
         * Answer:
         * We create the sum variable with the value of int 0
         * We then have a for loop that starts with i = 1, and runs until 1 <= 4
         * This loop stops when i becomes 5, since 5 <= 4 is false
         * Inside the loop, we do sum += i, which is the same as sum = sum + i
         * This means that this loop adds 1 + 2 + 3 + 4 to sum
         * So sum becomes 0 + 1 + 2 + 3 + 4 = 10
         * Therefore, this prints 10
         *
         * Q3: What is printed?
         * int n = 10;
         * while (n > 0) {
         * n -= 4;
         * }
         * System.out.println(n);
         * 
         * Answer:
         * We create the n variable with the value of int 10
         * We then have a while loop that runs while n > 0
         * The loop stops only when n becomes 0 or negative
         * Inside the loop, we do n -= 4, which is the same as n = n - 4
         * This means that each time the loop runs, we subtract 4 from n
         * The loop runs as follows:
         * 1st time: n = 10 - 4 = 6
         * 2nd time: n = 6 - 4 = 2
         * 3rd time: n = 2 - 4 = -2
         * Now n is -2, which is not greater than 0, so the loop stops
         * Therefore, this prints -2
         * 
         */

        System.out.println("\nModule 2, Choice and Iteration:");
        System.out.print("Q1: ");
        int x = 3;
        if (x > 3) {
            System.out.print("A");
        } else if (x == 3) {
            System.out.print("B");
        } else {
            System.out.print("C");
        }

        System.out.println(); // for newline, ignore this

        System.out.print("Q2: ");
        int sum = 0;
        for (int i = 1; i <= 4; i++) {
            sum += i;
        }
        System.out.println(sum);

        System.out.print("Q3: ");
        int n = 10;
        while (n > 0) {
            n -= 4;
        }
        System.out.println(n);

        System.out.println(); // for newline, ignore this

        /*
         * Q1: What is printed?
         * int[] a = {2, 4, 6};
         * a[1] = a[1] + 3;
         * System.out.println(Arrays.toString(a));
         * 
         * Answer:
         * We create an int array a with the values {2, 4, 6}
         * We then do a[1] = a[1] + 3;
         * Keep in mind, array indices start at 0, so a[1] is the second element of the
         * array
         * a[1] is currently 4, so we do a[1] = 4 + 3, which means a[1] becomes 7
         * Therefore, the array a is now {2, 7, 6}
         * So Arrays.toString(a) prints "[2, 7, 6]"
         *
         * Q2: What is printed?
         * int[][] grid = new int[2][3];
         * grid[0][2] = 5;
         * System.out.println(grid[1][2]);
         * 
         * Answer:
         * We create a 2D int array (matrix) called grid with 2 rows and 3 columns
         * By default, all values in the array are initialized to 0 because we didn't
         * set them unlike the other examples
         * We then do grid[0][2] = 5; so the element in the first row, third column
         * becomes 5
         * The grid now looks like this:
         * [ [0, 0, 5],
         * [0, 0, 0] ]
         * We then print grid[1][2], which is the element in the second row, third
         * column
         * This element is still 0, since we didn't change it
         * Therefore, this prints 0
         *
         * Q3: What is printed?
         * int[] b = {1, 2, 3, 4};
         * int count = 0;
         * for(int i = 0; i < b.length; i++) {
         * if (b[i] % 2 == 0){
         * count++;
         * }
         * }
         * System.out.println(count);
         * 
         * Answer:
         * We create an int array b with the values {1, 2, 3, 4}
         * We create an int variable count initialized to 0
         * We then have a for loop that iterates through each index of the array b
         * The loop begins at i = 0 and runs until i is greater than or equal to
         * b.length (which is 4)
         * Inside the loop, we check if b[i] % 2 == 0, which checks if the current
         * element is even
         * If it is even, we increase count by 1
         * The loop runs as follows:
         * i = 0: b[0] = 1, which is odd,
         * i = 1: b[1] = 2, which is even, count becomes 1
         * i = 2: b[2] = 3, which is odd,
         * i = 3: b[3] = 4, which is even, count becomes 2
         * Therefore, this prints 2
         * 
         * 
         */

        System.out.println("Module 3, Arrays:");
        // Q1
        System.out.print("Q1: ");
        // NOTE: WE ALREADY USED A SO I'LL USE ANOTHER VARIABLE NAME
        int[] h = { 2, 4, 6 };
        h[1] = h[1] + 3;
        System.out.println(java.util.Arrays.toString(h)); // [2, 7, 6]

        // Q2
        System.out.println("Q2: ");
        int[][] grid = new int[2][3];
        grid[0][2] = 5;
        // I'm gonna print out the grid so you guys can see
        System.out.println("The Grid looks like this:");
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("The Value of grid[1][2]: " + grid[1][2]); // 0
        System.out.println();

        

        // Q3
        System.out.print("Q3: ");
        // NOTE: ALREADY USED B, using a different variable name
        int[] z = { 1, 2, 3, 4 };
        int count = 0;
        for (int i = 0; i < z.length; i++) {
            if (z[i] % 2 == 0) {
                count++;
            }
        }
        System.out.println(count); // 2
    }

}
