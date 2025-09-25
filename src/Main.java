import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your birth month (1-12): ");
        int birthMonth = input.nextInt();

        if (birthMonth < 1 || birthMonth > 12) {
            System.out.println("Error you entered an invalid month " + birthMonth);
        } else  {
            System.out.println("Your birth month is " + birthMonth);
        }
        input.close();
    }
}
