import java.util.*;

public class AIMLIntegration {

    static Map<String, Integer> spamWords = new HashMap<>();
    static Map<String, Integer> normalWords = new HashMap<>();

    static Set<String> vocabulary = new HashSet<>();

    static int spamCount = 0;
    static int normalCount = 0;

    static int spamTotal = 0;
    static int normalTotal = 0;

    static void train(String message, boolean isSpam) {

        String[] words = message.toLowerCase().split("\\W+");

        for (String word : words) {

            if (word.isEmpty()) continue;

            vocabulary.add(word);

            if (isSpam) {
                spamWords.put(word,
                    spamWords.getOrDefault(word, 0) + 1);
                spamTotal++;
            } else {
                normalWords.put(word,
                    normalWords.getOrDefault(word, 0) + 1);
                normalTotal++;
            }
        }

        if (isSpam) {
            spamCount++;
        } else {
            normalCount++;
        }
    }

    static double calculateProbability(
        String message, boolean isSpam) {

        String[] words = message.toLowerCase().split("\\W+");

        Map<String, Integer> wordMap =
            isSpam ? spamWords : normalWords;

        int totalWords =
            isSpam ? spamTotal : normalTotal;

        double probability = Math.log(
            (isSpam ? spamCount : normalCount) /
            (double) (spamCount + normalCount));

        for (String word : words) {

            if (word.isEmpty()) continue;

            int count = wordMap.getOrDefault(word, 0);

            double wordProbability =
                (count + 1.0) /
                (totalWords + vocabulary.size());

            probability += Math.log(wordProbability);
        }

        return probability;
    }

    static String predict(String message) {

        double spamProbability =
            calculateProbability(message, true);

        double normalProbability =
            calculateProbability(message, false);

        return spamProbability > normalProbability
            ? "SPAM MESSAGE"
            : "NORMAL MESSAGE";
    }

    public static void main(String[] args) {

        // Training data

        train("Win money now", true);
        train("Congratulations you won a prize", true);
        train("Claim your free reward", true);
        train("Click here to win cash", true);

        train("Hello how are you", false);
        train("Are we meeting today", false);
        train("Please call me later", false);
        train("Have a nice day", false);

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println(" AI/ML SPAM DETECTION SYSTEM");
        System.out.println("================================");

        System.out.println("Machine Learning Model Trained!");

        while (true) {

            System.out.print(
                "\nEnter message (or type exit): ");

            String message = sc.nextLine();

            if (message.equalsIgnoreCase("exit")) {
                System.out.println("Program Closed!");
                break;
            }

            String result = predict(message);

            System.out.println("Prediction: " + result);
        }

        sc.close();
    }
}
