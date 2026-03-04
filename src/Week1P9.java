import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;
    String account;
    long time;

    Transaction(int id, int amount, String merchant, String account, long time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.time = time;
    }
}

class FraudDetector {

    List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public void findTwoSum(int target) {
        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);
                System.out.println("Two-Sum Pair Found: " + other.id + " & " + t.id);
            }

            map.put(t.amount, t);
        }
    }

    public void findTwoSumWithinHour(int target) {
        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);

                if (Math.abs(t.time - other.time) <= 3600) {
                    System.out.println("Two-Sum within 1 hour: " + other.id + " & " + t.id);
                }
            }

            map.put(t.amount, t);
        }
    }

    public void detectDuplicates() {
        Map<Integer, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {
            map.putIfAbsent(t.amount, new ArrayList<>());
            map.get(t.amount).add(t);
        }

        for (int amount : map.keySet()) {
            List<Transaction> list = map.get(amount);

            if (list.size() > 1) {
                for (int i = 0; i < list.size(); i++) {
                    for (int j = i + 1; j < list.size(); j++) {

                        Transaction a = list.get(i);
                        Transaction b = list.get(j);

                        if (a.merchant.equals(b.merchant) && !a.account.equals(b.account)) {
                            System.out.println("Duplicate Transaction: " + a.id + " & " + b.id);
                        }
                    }
                }
            }
        }
    }
}

public class Week1P9 {

    public static void main(String[] args) {

        FraudDetector detector = new FraudDetector();

        detector.addTransaction(new Transaction(1, 500, "StoreA", "Acc1", 1000));
        detector.addTransaction(new Transaction(2, 300, "StoreB", "Acc2", 1100));
        detector.addTransaction(new Transaction(3, 200, "StoreC", "Acc3", 1200));
        detector.addTransaction(new Transaction(4, 500, "StoreA", "Acc4", 1300));

        detector.findTwoSum(800);
        detector.findTwoSumWithinHour(800);
        detector.detectDuplicates();
    }
}