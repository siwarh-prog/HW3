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

		// For each character: string -> number of dictionaries mapping the character to it
		Map<Character, Map<String, Integer>> stringCounts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				Map<String, Integer> countsForChar =
						stringCounts.computeIfAbsent(c, k -> new HashMap<>());

				for (String s : dict.get(c)) {
					countsForChar.merge(s, 1, Integer::sum);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();

		for (Character c : stringCounts.keySet()) {
			int max = 0;

			for (int count : stringCounts.get(c).values()) {
				max = Math.max(max, count);
			}

			result.put(c, max);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15

		List<Integer> result = new ArrayList<>(lst);

		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});

		return result;
	}
}
