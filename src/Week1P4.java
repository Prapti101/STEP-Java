import java.util.*;

class PlagiarismDetector {

    private Map<String, Set<String>> index = new HashMap<>();
    private Map<String, List<String>> documentNgrams = new HashMap<>();
    private int n = 5;

    public void addDocument(String docId, String text) {
        String[] words = text.split("\\s+");
        List<String> ngrams = new ArrayList<>();

        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) {
                sb.append(words[i + j]).append(" ");
            }
            String gram = sb.toString().trim();
            ngrams.add(gram);

            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }

        documentNgrams.put(docId, ngrams);
    }

    public void analyzeDocument(String docId) {
        List<String> grams = documentNgrams.get(docId);
        Map<String, Integer> matchCount = new HashMap<>();

        for (String gram : grams) {
            Set<String> docs = index.getOrDefault(gram, new HashSet<>());
            for (String other : docs) {
                if (!other.equals(docId)) {
                    matchCount.put(other, matchCount.getOrDefault(other, 0) + 1);
                }
            }
        }

        int total = grams.size();

        for (String otherDoc : matchCount.keySet()) {
            int matches = matchCount.get(otherDoc);
            double similarity = (matches * 100.0) / total;

            System.out.println("Found " + matches + " matching n-grams with \"" + otherDoc + "\"");
            System.out.println("Similarity: " + similarity + "%");
        }
    }
}

public class Week1P4 {
    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("essay_089.txt",
                "machine learning is a powerful tool for solving many problems in computer science");

        detector.addDocument("essay_092.txt",
                "machine learning is a powerful tool for solving many complex problems in computer science");

        detector.addDocument("essay_123.txt",
                "machine learning is a powerful tool for solving many problems in computer science and engineering");

        detector.analyzeDocument("essay_123.txt");
    }
}