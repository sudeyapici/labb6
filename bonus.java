import java.util.Random;

public class bonus {
    public static void main(String[] args) {
        int students = 5;
        int quizzes = 4;
        int[][] scores = new int[students][quizzes];
        Random rand = new Random();


        for (int i = 0; i < students; i++) {
            for (int j = 0; j < quizzes; j++) {
                scores[i][j] = rand.nextInt(101);
            }
        }


        System.out.println("SCORES TABLE:");
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < quizzes; j++) {
                System.out.printf("%4d", scores[i][j]);  // düzgün hizalama
            }
            System.out.println();
        }


        System.out.println("\nStudent Averages:");
        for (int i = 0; i < students; i++) {
            double sum = 0;
            for (int j = 0; j < quizzes; j++) {
                sum += scores[i][j];
            }
            double avg = sum / quizzes;
            System.out.printf("Student %d average: %.2f%n", i, avg);
        }


        System.out.println("\nQuiz Averages:");
        for (int j = 0; j < quizzes; j++) {
            double sum = 0;
            for (int i = 0; i < students; i++) {
                sum += scores[i][j];
            }
            double avg = sum / students;
            System.out.printf("Quiz %d average: %.2f%n", j, avg);
        }


        int maxValue = -1;
        int maxStudent = 0;
        int maxQuiz = 0;

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < quizzes; j++) {
                if (scores[i][j] > maxValue) {
                    maxValue = scores[i][j];
                    maxStudent = i;
                    maxQuiz = j;
                }
            }
        }

        System.out.printf("%nHighest score: %d at location (student %d, quiz %d)%n",
                maxValue, maxStudent, maxQuiz);
    }
}
