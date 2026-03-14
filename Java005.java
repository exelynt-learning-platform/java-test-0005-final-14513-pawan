public class NumberPattern {
    public static void main(String[] args) {
        int n = 5;
        int currentNumber = 1;

        for (int i = 1; i <= n; i++) {   //Outer loop
            for (int j = 1; j <= i; j++) {   // inner loop
                System.out.print(currentNumber + " ");   // print the numbers
                currentNumber++; // count and incrementing the number
            }
            System.out.println();  // printing space for aligement 
        }
    }
}
