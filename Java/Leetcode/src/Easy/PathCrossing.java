package Easy;

import java.util.HashSet;
import java.util.Set;

public class PathCrossing {


    public boolean isPathCrossing(String path) {
        int x = 0, y = 0;
        // 출발점도 방문한 좌표다 - 빼면 원점으로 돌아오는 경로를 놓친다
        Set<Integer> visited = new HashSet<>();
        visited.add(encode(x, y));

        for (char move : path.toCharArray()) {
            switch (move) {
                case 'N' -> y++;
                case 'S' -> y--;
                case 'E' -> x++;
                case 'W' -> x--;
            }
            // add는 이미 있으면 false를 돌려주므로 확인과 추가를 한 번에 한다
            if (!visited.add(encode(x, y))) return true;
        }

        return false;
    }

    /**
     * 좌표를 정수 하나로 합친다.
     * y는 -10^4 ~ 10^4로 20001가지라 곱하는 수가 20001 이상이면
     * 음수가 섞여도 서로 다른 좌표가 같은 값이 되지 않는다.
     */
    private int encode(int x, int y) {
        return x * 20001 + y;
    }

    public static void main(String[] args) {
        PathCrossing solution = new PathCrossing();
        System.out.println(solution.isPathCrossing("NES"));
        System.out.println(solution.isPathCrossing("NESWW"));
    }
}
