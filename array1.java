import java.util.Scanner;

class Bomb {
    int[] array = new int[10];
    int n;

    public void inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements (up to 10): ");
        n = sc.nextInt();
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
    }

    public void printArray() {
        System.out.print("Array elements: ");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public void sumAndAverage() {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += array[i];
        }
        double avg = (double) sum / n;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
    }

    public void findMax() {
        int max = array[0];
        for (int i = 1; i < n; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println("Maximum value: " + max);
    }
}

public class array1 {
    public static void main(String[] args) {
        Bomb b = new Bomb();
        b.inputArray();
        b.printArray();
        b.sumAndAverage();
        b.findMax();
    }
}