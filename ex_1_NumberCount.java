import java.util.Scanner;

public class ex_1_NumberCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[100]; 
        int count = 0;

        System.out.println("Enter positive integers (-999 to end):");


        while (true) {
            int num = scanner.nextInt();
            if (num == -999) break;
            if (num > 0) {
                numbers[count++] = num;
            } else {
                System.out.println("Please enter only positive integers.");
            }
        }


        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }


        System.out.println("\nNumber\tCount");
        int i = 0;
        while (i < count) {
            int currentNum = numbers[i];
            int freq = 0;
            while (i < count && numbers[i] == currentNum) {
                freq++;
                i++;
            }
            System.out.println(currentNum + "\t" + freq);
        }

        scanner.close();
    }
}
