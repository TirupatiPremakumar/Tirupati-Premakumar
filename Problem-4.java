import java.util.*;
import java.util.stream.Collectors;
public class Problem4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter integers separated by spaces or commas:");
            String n = sc.nextLine().trim();
            if (n.isEmpty()) {
                System.out.println("Input empty.");
                return;
            }
            String normalized = n.replaceAll(",", " ");
            String[] tokens = normalized.split("\\s+");

            List<Integer> numbers = new ArrayList<>();
            for (String t : tokens) {
                try {
                    if (t.trim().isEmpty()) continue;
                    numbers.add(Integer.parseInt(t.trim()));
                } catch (NumberFormatException ex) {
                }
            }

            Map<Integer, Integer> counts = new LinkedHashMap<>();
            for (int d = 1; d <= 9; d++) counts.put(d, 0);

            for (int num : numbers) {
                for (int d = 1; d <= 9; d++) {
                    if (num % d == 0) counts.put(d, counts.get(d) + 1);
                }
            }

            String output = counts.entrySet().stream()
                .map(e -> e.getKey() + ": " + e.getValue())
                .collect(Collectors.joining(", ", "{", "}"));

            System.out.println(output);
        } finally {
            sc.close();
        }
    }
}

