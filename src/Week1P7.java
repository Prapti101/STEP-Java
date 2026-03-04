import java.util.*;

class AutocompleteSystem {

    private Map<String, Integer> frequency = new HashMap<>();

    public void addQuery(String query) {
        frequency.put(query, frequency.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {
        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            if (entry.getKey().startsWith(prefix)) {
                pq.add(entry);
            }
        }

        List<String> result = new ArrayList<>();
        int k = 10;

        while (!pq.isEmpty() && k-- > 0) {
            Map.Entry<String, Integer> e = pq.poll();
            result.add(e.getKey() + " (" + e.getValue() + " searches)");
        }

        return result;
    }

    public void updateFrequency(String query) {
        frequency.put(query, frequency.getOrDefault(query, 0) + 1);
        System.out.println(query + " → Frequency: " + frequency.get(query));
    }
}

public class Week1P7 {
    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.addQuery("java tutorial");
        system.addQuery("javascript");
        system.addQuery("java download");
        system.addQuery("java tutorial");
        system.addQuery("java 21 features");

        List<String> suggestions = system.search("jav");

        for (int i = 0; i < suggestions.size(); i++) {
            System.out.println((i + 1) + ". " + suggestions.get(i));
        }

        system.updateFrequency("java 21 features");
        system.updateFrequency("java 21 features");
    }
}