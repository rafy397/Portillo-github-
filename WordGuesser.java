//Project 3 Word Guesser Class
//Rafael Carrero III
import java.util.*;

public class WordGuesser {

    private Set<String> words;          // remaining possible words
    private Set<Character> guesses;     // guessed letters
    private int guessesLeft;
    private String pattern;
    /**
    * Constructs a WordGuesser using a given dictionary of words,
    * filtering only words of the specified length and initializing
    * guesses and pattern.
    */
    public WordGuesser(Collection<String> words, int length, int max) {
        this.words = new HashSet<>();
        for (String w : words) {
            if (w.length() == length) {
                this.words.add(w);
            }
        }

        this.guesses = new TreeSet<>();
        this.guessesLeft = max;

        // build initial pattern: "-----"
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append("-");
        }
        this.pattern = sb.toString();
    }
    /**
    * Returns the current set of possible words that match
    * the current pattern and guesses.
    */
    public Set<String> words() {
        return words;
    }
    /**
    * Returns the number of guesses the user has left.
    */
    public int guessesLeft() {
        return guessesLeft;
    }
    /**
    * Returns the set of characters the user has guessed so far.
    */
    public Set<Character> guesses() {
        return guesses;
    }
    /**
    * Returns the current pattern showing correctly guessed letters
    * and dashes for unknown letters.
    */
    public String pattern() {
        return pattern;
    }
     /**
     * Processes a user's guess by grouping words into pattern families,
     * selecting the largest group (cheating strategy), updating the pattern,
     * and returning how many times the guessed letter appears.
     *
     * Throws IllegalStateException if no guesses remain or game is over.
     * Throws IllegalArgumentException if the letter was already guessed.
     */
    public int record(char guess) {
        if (guessesLeft < 1 || !pattern.contains("-")) {
            throw new IllegalStateException();
        }

        if (guesses.contains(guess)) {
            throw new IllegalArgumentException();
        }

        guesses.add(guess);

        //group words by pattern
        Map<String, Set<String>> map = new HashMap<>();

        for (String word : words) {
            String newPattern = buildPattern(word, guess);

            if (!map.containsKey(newPattern)) {
                map.put(newPattern, new HashSet<>());
            }
            map.get(newPattern).add(word);
        }

        //find largest group
        String bestPattern = pattern;
        int maxSize = 0;

        for (String key : map.keySet()) {
            int size = map.get(key).size();
            if (size > maxSize) {
                maxSize = size;
                bestPattern = key;
            }
        }

        //update words + pattern
        words = map.get(bestPattern);

        int count = countOccurrences(bestPattern, guess);

        if (count == 0) {
            guessesLeft--;
        }

        pattern = bestPattern;

        return count;
    }

    /**
    * Builds a new pattern for a given word based on the current guess
    * and previously revealed letters.
    */
    private String buildPattern(String word, char guess) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);

            if (current == guess) {
                sb.append(guess);
            } else if (pattern.charAt(i) != '-') {
                sb.append(pattern.charAt(i));
            } else {
                sb.append("-");
            }
        }
        return sb.toString();
    }

    /**
    * Counts how many times a guessed character appears in a pattern.
    */
    private int countOccurrences(String pattern, char guess) {
        int count = 0;
        for (int i = 0; i < pattern.length(); i++) {
            if (pattern.charAt(i) == guess) {
                count++;
            }
        }
        return count;
    }
}
