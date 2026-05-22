package HashMap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class frequencyCount {
    static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 8, 3, 2, 2, 2, 5, 1);


        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : numbers) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        System.out.println("Frequency Map: " + counts);


        }
    }

