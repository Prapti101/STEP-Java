import java.util.*;

class MultiLevelCache {

    private LinkedHashMap<String, String> L1;
    private HashMap<String, String> L2;
    private HashMap<String, String> L3;
    private HashMap<String, Integer> accessCount;

    private int L1_CAPACITY = 3;

    MultiLevelCache() {

        L1 = new LinkedHashMap<>(L1_CAPACITY, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > L1_CAPACITY;
            }
        };

        L2 = new HashMap<>();
        L3 = new HashMap<>();
        accessCount = new HashMap<>();
    }

    public void addVideo(String id, String data) {
        L3.put(id, data);
    }

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            System.out.println("L1 Cache HIT");
            accessCount.put(id, accessCount.getOrDefault(id, 0) + 1);
            return L1.get(id);
        }

        if (L2.containsKey(id)) {
            System.out.println("L2 Cache HIT");
            promoteToL1(id, L2.get(id));
            accessCount.put(id, accessCount.getOrDefault(id, 0) + 1);
            return L2.get(id);
        }

        if (L3.containsKey(id)) {
            System.out.println("L3 Database HIT");
            promoteToL2(id, L3.get(id));
            accessCount.put(id, accessCount.getOrDefault(id, 0) + 1);
            return L3.get(id);
        }

        return "Video not found";
    }

    private void promoteToL1(String id, String data) {
        L1.put(id, data);
    }

    private void promoteToL2(String id, String data) {
        L2.put(id, data);
    }

    public void invalidate(String id) {
        L1.remove(id);
        L2.remove(id);
        L3.remove(id);
    }

    public void printStats() {
        System.out.println("L1 Size: " + L1.size());
        System.out.println("L2 Size: " + L2.size());
        System.out.println("L3 Size: " + L3.size());
    }
}

public class Week1P10 {

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        cache.addVideo("vid1", "Movie A");
        cache.addVideo("vid2", "Movie B");
        cache.addVideo("vid3", "Movie C");

        System.out.println(cache.getVideo("vid1"));
        System.out.println(cache.getVideo("vid1"));
        System.out.println(cache.getVideo("vid2"));

        cache.printStats();
    }
}