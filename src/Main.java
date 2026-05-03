import java.util.Random;

public class Main {
    public static void main(String[] args) {
        MyHashTable<Testing, Integer> table = new MyHashTable<>(11);

        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            Testing key = new Testing(rand.nextInt(1000), rand.nextInt(1000));
            table.put(key, i);
        }
        table.printBuckets();
    }
}