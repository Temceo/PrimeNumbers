public class Main {
    public static void main (String[] args) {
        int count = 0;
        for(int i = 2; i < 50; i++) {
            if(count == 5) break;
            if(isPrime(i)) {
                System.out.println(i + " is a prime number");
                count++;
            }
        }
    }

    public static boolean isPrime(int wholeNumber) {
        if(wholeNumber <= 2) return wholeNumber == 2;

        for(int divisor = 2; divisor <= wholeNumber / 2 ; divisor++) {
            System.out.println("Whole number: " + wholeNumber);
            System.out.println("Half of whole number: " + wholeNumber / 2);
            if(wholeNumber % divisor == 0) return false;
        }
        return true;
    }
}
