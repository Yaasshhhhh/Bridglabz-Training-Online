import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class JerseyTally {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of tags: ");
        int n = sc.nextInt();

        Map<Integer, Integer> count = new LinkedHashMap<>();
        System.out.println("Enter " + n + " jersey tags:");
        for (int i = 0; i < n; i++) {
            int tag = sc.nextInt();
            count.put(tag, count.getOrDefault(tag, 0) + 1);
        }
        sc.close();

        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue() + " player(s)");
        }
    }
}
