import java.util.*;
public class Week1P1 {
    private HashMap<String, Integer> users = new HashMap<>();
    private HashMap<String, Integer> attempts = new HashMap<>();
    public void register(String username, int id) {
        users.put(username, id);
    }
    public boolean checkAvailability(String username) {
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);
        return !users.containsKey(username);
    }

    public List<String> suggestAlternatives(String username) {
        List<String> list = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            String temp = username + i;
            if (!users.containsKey(temp)) {
                list.add(temp);
            }
        }
        if (username.contains("_")) {
            String temp = username.replace("_", ".");
            if (!users.containsKey(temp)) {
                list.add(temp);
            }
        }
        return list;
    }
    public String getMostAttempted() {
        String res = "";
        int max = 0;

        for (String key : attempts.keySet()) {
            if (attempts.get(key) > max) {
                max = attempts.get(key);
                res = key;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        Week1P1 s = new Week1P1();

        s.register("john_doe", 1);
        s.register("admin", 2);

        System.out.println(s.checkAvailability("john_doe"));
        System.out.println(s.checkAvailability("jane_smith"));
        System.out.println(s.suggestAlternatives("john_doe"));
        System.out.println(s.getMostAttempted());
    }
}
