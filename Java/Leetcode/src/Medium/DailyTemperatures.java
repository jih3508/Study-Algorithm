package Medium;

import java.util.Arrays;
import java.util.Stack;

public class DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {

        int size = temperatures.length;

        int[] answer = new int[size];
        Stack<int []> stack = new Stack<>();
        stack.push(new int[]{0, temperatures[0]});

        for (int i = 1; i < size; i++) {
            while(!stack.isEmpty()){
                int[] before = stack.pop();
                if(temperatures[i] > before[1]){
                    answer[before[0]] = i - before[0];
                    break;
                }

            }

            stack.push(new int[] {i, temperatures[i]});
        }

        return answer;
    }

    public static void main(String[] args) {

        DailyTemperatures solution = new DailyTemperatures();
        System.out.println(Arrays.toString(solution.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73})));
        System.out.println(Arrays.toString(solution.dailyTemperatures(new int[]{30,40,50,60})));
        System.out.println(Arrays.toString(solution.dailyTemperatures(new int[]{30,60,90})));

    }
}
