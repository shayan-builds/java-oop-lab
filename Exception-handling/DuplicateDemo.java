import java.util.Scanner;

class DuplicateNumberException extends Exception {
    DuplicateNumberException(String message) {
        super(message);
    }
}

public class DuplicateDemo {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int arr[] = new int[10];

        try {
            System.out.print("Enter 10 integers: ");

            for (int i = 0; i < 10; i++) {
                arr[i] = sc.nextInt();

                for (int j = 0; j < i; j++) {
                    if (arr[i] == arr[j]) {
                        throw new DuplicateNumberException(
                            "Duplicate number found: " + arr[i]
                        );
                    }
                }
            }

            System.out.println("All numbers are unique.");
        }
        catch (DuplicateNumberException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}