import java.util.Arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * 用等价类划分覆盖一般输入、公共前缀、拼接并列、零与重复值。
 * 对最短长度和 int 取值做边界测试，并通过小规模全排列独立校验。
 */
public class L2024213134_16_Test {
    private final Solution solution = new Solution();

    // 目的：核对题目样例。用例：[10,2] 和 [3,30,34,5,9]。
    @Test
    void matchesExamples() {
        assertEquals("210", solution.largestNumber(new int[]{10, 2}));
        assertEquals("9534330", solution.largestNumber(new int[]{3, 30, 34, 5, 9}));
    }

    // 目的：检验公共前缀的排序。用例：[12,121] 和 [830,8308]。
    @Test
    void ordersSharedPrefixes() {
        assertEquals("12121", solution.largestNumber(new int[]{12, 121}));
        assertEquals("8308830", solution.largestNumber(new int[]{830, 8308}));
    }

    // 目的：保留重复值并处理拼接并列。用例：[12,1212,12]。
    @Test
    void handlesTiesAndDuplicates() {
        assertEquals("12121212", solution.largestNumber(new int[]{12, 1212, 12}));
    }

    // 目的：区分全零和混合零。用例：[0,0,0] 和 [0,10,0,2]。
    @Test
    void handlesZeros() {
        assertEquals("0", solution.largestNumber(new int[]{0, 0, 0}));
        assertEquals("21000", solution.largestNumber(new int[]{0, 10, 0, 2}));
    }

    // 目的：复现原比较器的 int 截断。用例：[1,500000000]。
    @Test
    void handlesIntTruncationCase() {
        assertEquals("5000000001", solution.largestNumber(new int[]{1, 500_000_000}));
    }

    // 目的：覆盖拼接超出 long 的情况。用例：[2147483647,1000000000]。
    @Test
    void handlesConcatenationBeyondLong() {
        assertEquals("21474836471000000000",
                solution.largestNumber(new int[]{Integer.MAX_VALUE, 1_000_000_000}));
    }

    // 目的：覆盖最短非空输入。用例：[7] 和 [0]。
    @Test
    void handlesSingleElement() {
        assertEquals("7", solution.largestNumber(new int[]{7}));
        assertEquals("0", solution.largestNumber(new int[]{0}));
    }

    // 目的：验证不会就地修改调用者传入的数组。
    @Test
    void preservesInputOrder() {
        int[] input = {3, 30, 34, 5, 9};
        int[] original = input.clone();

        assertEquals("9534330", solution.largestNumber(input));
        assertArrayEquals(original, input);
    }


    // 目的：用全排列独立校验。用例：从 {0,1,10,12,121} 取长度 1 至 5 的数组。
    @Test
    void agreesWithBruteForce() {
        int[] values = {0, 1, 10, 12, 121};
        for (int length = 1; length <= 5; length++) {
            compareAllInputs(values, new int[length], 0);
        }
    }

    private void compareAllInputs(int[] values, int[] input, int index) {
        if (index == input.length) {
            String best = largestPermutation(input, new boolean[input.length], "", 0);
            assertEquals(best.charAt(0) == '0' ? "0" : best,
                    solution.largestNumber(input), () -> Arrays.toString(input));
            return;
        }
        for (int value : values) {
            input[index] = value;
            compareAllInputs(values, input, index + 1);
        }
    }

    private String largestPermutation(
            int[] input, boolean[] used, String prefix, int depth) {
        if (depth == input.length) {
            return prefix;
        }
        String best = "";
        for (int i = 0; i < input.length; i++) {
            if (!used[i]) {
                used[i] = true;
                String candidate = largestPermutation(
                        input, used, prefix + input[i], depth + 1);
                if (candidate.compareTo(best) > 0) {
                    best = candidate;
                }
                used[i] = false;
            }
        }
        return best;
    }
}
