/**
 * implemented and tested Beibarys SE-2437
 * The KMP - aka Knuth–Morris–Pratt algorithm was designed
 * to find a specific pattern in a text in linear time.
 * O(N + M) time
 *  N - length of text
 *  M - length of pattern
 *  but we say linear because of both parts are linear
 * O(M) space.
 */
public class KMP {
    /**
     * Searches for all occurrences of the pattern in the text
     * and prints the indexes.
     *
     * @param pattern search pattern; cannot be {@code null}
     * @param text the text we are looking for; cannot be {@code null}
     * @throws NullPointerException if {@code pattern} or {@code text} are equal to {@code null}
     */
    void search(String pattern, String text) {
        if (pattern == null || text == null) {
            throw new NullPointerException("pattern and text must not be null");
        }

        int M = pattern.length();
        int N = text.length();

        //Longest Prefix that is also a Suffix
        int[] LPS = computeLPSArray(pattern, M);

        //The pointer j runs back and forth according to the pattern
        int j = 0;

        //The i pointer in the text never goes back, which makes the algorithm linear.
        int i = 0;
        while (i < N) {
            /**
             * if the letters match,
             * then jump to the next letter according to the pattern and text.\
             */
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            /**
             * if the j letter that checks for pattern matching has reached the end,
             * then it will be equal to the length of the pattern, that is, M,
             * then the pattern has been found and it is located
             * on the i - j index in the text
             * then j jumps to a position where the match CAN continue j = LPS[j - 1];.
             */
            if (j == M) {
                System.out.println("Found pattern at index " + (i - j));
                j = LPS[j - 1];
            }

            /**
             * we are faced with a discrepancy
             * but if(j != 0) we have already gone through part of the pattern
             * then j jumps to a position where the match CAN continue j = LPS[j - 1];.
             *
             * if (j == 0)  we just started comparing the template, and nothing matched,
             * so there's no point going back, so we need to move on through the text.
             */
            else if (i < N && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = LPS[j - 1];
                } else {
                    i = i + 1;
                }
            }

        }
    }

    /**
     * preprocesses the pattern, building the LPS (Longest Prefix Suffix) array
     * and return it
     * @param pattern search pattern and passed to make an LPS array
     * @param M length of pattern
     */
    public int[] computeLPSArray(String pattern, int M) {
        int[] LPS = new int[M];
        int len = 0; // the current length of the largest prefix = suffix
        int i = 1; // the current letter in the pattern
        LPS[0] = 0;


        while (i < M) {
            /**
             * Comparing the current character of the pattern with
             * the character that corresponds
             * to the length of the already matched prefix (len)
             */
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                LPS[i] = len;
                i++;
            }
            else { //the characters didn't match
                /**
                 * there is a non-empty matching prefix
                 * roll back to its previous length
                 * to check if the match can continue
                 */
                if (len != 0) {
                    len = LPS[len - 1];
                }

                /**
                 * there is no matching prefix LPS[i] = 0
                 * going further along the pattern
                 */
                else {
                    LPS[i] = len;
                    i++;
                }
            }
        }
        return LPS;
    }
}