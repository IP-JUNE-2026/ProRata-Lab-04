import java.util.Scanner;

public class IT25102138Lab4Q2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter exam marks (out of 100): ");
        double examMarks = input.nextDouble();

        System.out.print("Please enter lab submissions marks (out of 100): ");
        double labMarks = input.nextDouble();

        // Validate marks
        if (examMarks < 0 || examMarks > 100 ||
            labMarks < 0 || labMarks > 100) {

            System.out.println("Invalid input for exam marks. Terminating program.");
            return;
        }

        System.out.print("Please enter the percentage given for the exam: ");
        double examPercentage = input.nextDouble();

        System.out.print("Please enter the percentage given for the lab submission: ");
        double labPercentage = input.nextDouble();

        // Validate percentages
        if (examPercentage + labPercentage != 100) {
            System.out.println("The percentages must add up to 100. Terminating program.");
            return;
        }

        // Calculate final mark
        double finalMark =
                (examMarks * examPercentage / 100) +
                (labMarks * labPercentage / 100);

        System.out.println("Final Exam Mark is : " + finalMark);
    }
}