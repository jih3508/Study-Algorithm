package Easy;

public class BackspaceStringCompare {

    public boolean backspaceCompare(String s, String t) {

        return typeText(s).equals(typeText(t));
    }

    /**
     * 백스페이스를 모두 적용한 최종 문자열을 만든다.
     * str: 입력한 키 순서
     */
    private String typeText(String str){

        // '#'은 항상 가장 최근 글자를 지우므로 끝에서만 넣고 빼는 스택이면 충분
        StringBuilder stack = new StringBuilder();
        for(char ch : str.toCharArray()){
            if(ch != '#'){
                stack.append(ch);
            }else if(stack.length() > 0){
                // 빈 상태의 '#'은 무시해야 하므로 길이를 먼저 확인
                stack.deleteCharAt(stack.length() - 1);
            }
        }

        return stack.toString();
    }

    public static void main(String[] args) {
        BackspaceStringCompare solution = new BackspaceStringCompare();
        System.out.println(solution.backspaceCompare("ab#c", "ad#c"));
        System.out.println(solution.backspaceCompare("ab##", "c#d#"));
        System.out.println(solution.backspaceCompare("a#c", "b"));
        System.out.println(solution.backspaceCompare("y#fo##f", "y#f#o##f"));
    }

}
