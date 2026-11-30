package Easy;

import java.util.Arrays;

public class AssignCookies {

    public int findContentChildren(int[] g, int[] s) {

        // 둘 다 오름차순이어야 작은 쿠키를 덜 까다로운 아이부터 맞춰 볼 수 있다
        Arrays.sort(g);
        Arrays.sort(s);

        int count = 0;
        int gIndex = 0;
        int sIndex = 0;

        // 아이와 쿠키 중 한쪽이 바닥나면 더 만족시킬 방법이 없다
        while(gIndex < g.length && sIndex < s.length){
            // 조건을 만족하는 가장 작은 쿠키를 바로 준다
            // 더 큰 쿠키는 뒤의 까다로운 아이를 위해 남겨 두는 게 손해가 없다
            if(g[gIndex] <= s[sIndex]){
                count++;
                gIndex++;
            }
            // 쿠키는 주든 못 주든 넘긴다
            // 지금 아이도 못 채운 쿠키는 뒤의 더 까다로운 아이도 못 채운다
            sIndex++;
        }


        return count;
    }

    public static void main(String[] args) {

        AssignCookies solution = new AssignCookies();
        System.out.println(solution.findContentChildren(new int[] {1, 2, 3}, new int[]{1, 1}));
        System.out.println(solution.findContentChildren(new int[] {1, 2}, new int[]{1, 2, 3}));
    }

}
