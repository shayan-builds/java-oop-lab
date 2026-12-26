
public class ArrayDemo {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        int sum = 0;
        int largest = numbers[0];

        System.out.println("Array Elements:");

        for (int i = 0; i < numbers.length; i++) {

            System.out.println(numbers[i]);

            sum += numbers[i];

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / numbers.length);
        System.out.println("Largest Element: " + largest);
    }
}
