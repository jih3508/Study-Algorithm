package C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class RegistrationSystem {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        // 이름별 요청 횟수를 기억해 두면 name1부터 다시 찾지 않아도 된다
        Map<String, Integer> names = new HashMap<>();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String name = br.readLine();
            int count = names.merge(name, 1, Integer::sum);

            if (count == 1) {
                sb.append("OK");
            } else {
                // 첫 요청은 번호 없이 등록되므로 붙일 번호는 횟수보다 1 작다
                sb.append(name).append(count - 1);
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }
}
