package Easy;

public class LongestPalindrome {

    public int longestPalindrome(String s) {

        // 영문자는 ASCII 128 안에 들어가므로 Map 대신 배열로 바로 센다
        int[] counter = new int[128];

        for (char alpha : s.toCharArray()) {
            counter[alpha]++;
        }

        int length = 0;
        boolean hasOdd = false;

        for (int freq : counter) {
            // 홀수 개여도 짝수만큼은 양쪽에 쓸 수 있다 (3개 -> 2개 사용)
            length += (freq / 2) * 2;

            if (freq % 2 == 1) {
                hasOdd = true;
            }
        }

        // 가운데 자리는 하나뿐이라 홀수 글자가 몇 개든 +1은 한 번만
        return hasOdd ? length + 1 : length;
    }

    public static void main(String[] args) {
        LongestPalindrome solution = new LongestPalindrome();
        System.out.println(solution.longestPalindrome("abccccdd"));
        System.out.println(solution.longestPalindrome("a"));
    }
}
