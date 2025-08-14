import java.util.Scanner;

public class StudentGrades {

    public static double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Scores array cannot be null.");
        }
        if (scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        int sum = 0;
        for (int s : scores) {
            if (s < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }
            if (s > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }
            sum += s;
        }

        double avg = (double) sum / scores.length;

        if (avg < 40) {
            throw new FailedSignificantlyException(
                    "Student average is " + avg + ", which is a significant failure."
            );
        }

        return avg;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter scores (comma-separated): ");
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                throw new IllegalArgumentException("Scores array cannot be empty.");
            }

            String[] parts = input.split(",");
            int[] scores = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                scores[i] = Integer.parseInt(parts[i].trim());
            }

            double avg = calculateAverage(scores);
            System.out.println("Average score: " + avg);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}