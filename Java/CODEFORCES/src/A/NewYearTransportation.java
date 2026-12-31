package A;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NewYearTransportation {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        // 칸 번호가 1부터라서 a[i]를 i번 칸의 이동 칸 수로 맞춤
        int[] a = new int[n];

        for (int i = 1; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }

        int now = 1;
        // 앞으로만 이동하므로 t에 닿거나 지나친 순간 결과가 정해짐
        while (now < t) {
            now += a[now];
        }

        System.out.println(now == t ? "YES" : "NO");

    }
}
