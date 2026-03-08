public class EvenOrOdd {

    public static void main(String[] args) {


        int num = (int)(Math.random() * 100) + 1;


        System.out.println("Random number generated: " + num);


        if (num % 2 == 0) {
            System.out.println("The number is even.");
        }
        else {
            System.out.println("The number is odd.");
        }

    }
}
