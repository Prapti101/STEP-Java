import java.util.*;

class DNSEntry {
    String domain;
    String ip;
    long expiryTime;

    DNSEntry(String domain, String ip, long ttl) {
        this.domain = domain;
        this.ip = ip;
        this.expiryTime = System.currentTimeMillis() + ttl * 1000;
    }

    boolean isExpired() {
        return System.currentTimeMillis() > expiryTime;
    }
}

class DNSCache {

    private int capacity;
    private Map<String, DNSEntry> cache;
    private LinkedHashMap<String, DNSEntry> lru;
    private int hits = 0;
    private int misses = 0;

    DNSCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();
        lru = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {
            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                hits++;
                lru.get(domain);
                return "Cache HIT → " + entry.ip;
            } else {
                cache.remove(domain);
                lru.remove(domain);
            }
        }

        misses++;
        String ip = queryUpstreamDNS(domain);
        DNSEntry newEntry = new DNSEntry(domain, ip, 300);

        if (cache.size() >= capacity) {
            String oldest = lru.keySet().iterator().next();
            cache.remove(oldest);
            lru.remove(oldest);
        }

        cache.put(domain, newEntry);
        lru.put(domain, newEntry);

        return "Cache MISS → Query upstream → " + ip;
    }

    private String queryUpstreamDNS(String domain) {
        return "172.217.14." + new Random().nextInt(255);
    }

    public void getCacheStats() {
        int total = hits + misses;
        double hitRate = total == 0 ? 0 : (hits * 100.0 / total);
        System.out.println("Hit Rate: " + hitRate + "%");
    }
}

public class Week1P3 {
    public static void main(String[] args) throws Exception {

        DNSCache dns = new DNSCache(5);

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("facebook.com"));
        System.out.println(dns.resolve("google.com"));

        dns.getCacheStats();
    }
}