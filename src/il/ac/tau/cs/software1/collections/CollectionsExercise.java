package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Character character = entry.getKey();
				result.putIfAbsent(character, 0);
				Map<String, Integer> stringCounts =
						counts.computeIfAbsent(character, key -> new HashMap<>());
				for (String value : entry.getValue()) {
					int count = stringCounts.getOrDefault(value, 0) + 1;
					stringCounts.put(value, count);
					if (count > result.get(character)) {
						result.put(character, count);
					}
				}
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, new Comparator<Integer>() {
			@Override
			public int compare(Integer first, Integer second) {
				double firstCosine = Math.cos(first % p);
				double secondCosine = Math.cos(second % p);
				return Double.compare(firstCosine, secondCosine);
			}
		});
		return sorted;
	}
}
