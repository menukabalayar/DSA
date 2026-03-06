import java.util.*;

public class MarketingKeywordBreaker {

    // Main function to return all possible keyword sentences
    public static List<String> breakKeywords(String userQuery, List<String> keywordDict) {
        Set<String> dictionary = new HashSet<>(keywordDict);   // For fast lookup
        Map<String, List<String>> memo = new HashMap<>();      // For memoization
        return solve(userQuery, dictionary, memo);
    }

    // Recursive function
    private static List<String> solve(String remaining, Set<String> dict, Map<String, List<String>> memo) {

        // If already solved, return stored result
        if (memo.containsKey(remaining)) {
            return memo.get(remaining);
        }

        List<String> sentences = new ArrayList<>();

        // Base case: if string is empty
        if (remaining.length() == 0) {
            sentences.add("");
            return sentences;
        }

        // Try every possible prefix
        for (int i = 1; i <= remaining.length(); i++) {
            String prefix = remaining.substring(0, i);

            // If prefix is a valid keyword
            if (dict.contains(prefix)) {
                String rest = remaining.substring(i);

                // Recursively solve for the remaining string
                List<String> subSentences = solve(rest, dict, memo);

                // Combine prefix with sub-results
                for (String sub : subSentences) {
                    if (sub.isEmpty()) {
                        sentences.add(prefix);
                    } else {
                        sentences.add(prefix + " " + sub);
                    }
                }
            }
        }

        // Store result to avoid recomputation
        memo.put(remaining, sentences);
        return sentences;
    }

    // Driver code
    public static void main(String[] args) {
        String userQuery = "nepaltrekkingguide";
        List<String> marketingKeywords = Arrays.asList("nepal", "trekking", "guide", "nepaltrekking");

        List<String> result = breakKeywords(userQuery, marketingKeywords);

        System.out.println("Possible Keyword Sentences:");
        for (String sentence : result) {
            System.out.println(sentence);
        }
    }
}
