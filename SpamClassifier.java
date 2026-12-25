import java.io.*;
import java.util.*;

public class SpamClassifier {

    static Map<String, Integer> spamWords = new HashMap<>();
    static Map<String, Integer> hamWords = new HashMap<>();

    static Set<String> vocabulary = new HashSet<>();

    static int spamMessages = 0;
    static int hamMessages = 0;
    static int totalSpamWords = 0;
    static int totalHamWords = 0;

    public static void main(String[] args) {
        try {
            String datasetPath = findDataset();
            trainModel(datasetPath);

            System.out.println("\n================================");
            System.out.println("     AI SPAM EMAIL CLASSIFIER");
            System.out.println("================================");
            System.out.println("Dataset: " + datasetPath);
            System.out.println("Training messages: "
                    + (spamMessages + hamMessages));
            System.out.println("Unique words learned: "
                    + vocabulary.size());
            System.out.println("\nThe AI model is ready!");

            try (Scanner sc = new Scanner(System.in)) {
                while (true) {
                    System.out.print(
                        "\nEnter a message (or type exit): "
                    );

                    String message = sc.nextLine();

                    if (message.equalsIgnoreCase("exit")) {
                        System.out.println("Program closed. Goodbye!");
                        break;
                    }

                    System.out.println(
                        "Prediction: " + predict(message)
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("\nERROR: " + e.getMessage());
            System.out.println(
                "Please check that data/messages.csv exists."
            );
        }
    }

    static String findDataset() throws IOException {
    File current = new File(System.getProperty("user.dir"))
            .getAbsoluteFile();

    System.out.println("Java is running from: "
            + current.getCanonicalPath());

    for (int i = 0; i < 10 && current != null; i++) {
        File candidate = new File(current, "data/messages.csv");

        if (candidate.isFile()) {
            System.out.println("Dataset found!");
            return candidate.getCanonicalPath();
        }

        current = current.getParentFile();
    }

    throw new IOException(
        "messages.csv was not found. Check the data folder location."
    );
    }

    static void trainModel(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(
                new FileReader(filename))) {

            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split(",", 2);

                if (parts.length != 2) {
                    continue;
                }

                String label = parts[0].trim().toLowerCase();
                String text = parts[1].trim().toLowerCase();

                if (!label.equals("spam") && !label.equals("ham")) {
                    continue;
                }

                if (label.equals("spam")) {
                    spamMessages++;
                } else {
                    hamMessages++;
                }

                for (String word : text.split("\\W+")) {
                    if (word.isEmpty()) {
                        continue;
                    }

                    vocabulary.add(word);

                    if (label.equals("spam")) {
                        spamWords.put(
                            word, spamWords.getOrDefault(word, 0) + 1
                        );
                        totalSpamWords++;
                    } else {
                        hamWords.put(
                            word, hamWords.getOrDefault(word, 0) + 1
                        );
                        totalHamWords++;
                    }
                }
            }
        }

        if (spamMessages == 0 || hamMessages == 0) {
            throw new IOException(
                "Dataset must contain both ham and spam messages."
            );
        }
    }

    static String predict(String message) {
        String[] words = message.toLowerCase().split("\\W+");

        double spamScore = Math.log(
            (double) spamMessages / (spamMessages + hamMessages)
        );

        double hamScore = Math.log(
            (double) hamMessages / (spamMessages + hamMessages)
        );

        for (String word : words) {
            if (word.isEmpty()) {
                continue;
            }

            spamScore += Math.log(
                (spamWords.getOrDefault(word, 0) + 1.0)
                / (totalSpamWords + vocabulary.size() + 1.0)
            );

            hamScore += Math.log(
                (hamWords.getOrDefault(word, 0) + 1.0)
                / (totalHamWords + vocabulary.size() + 1.0)
            );
        }

        if (spamScore > hamScore) {
            return "SPAM";
        } else {
            return "HAM (Normal Message)";
        }
    }
}