var backspaceCompare = function(s, t) {
    /**
     * 백스페이스를 모두 적용한 최종 문자열을 만든다.
     * str: 입력한 키 순서
     */
    const typeText = (str) =>{
        // '#'은 항상 가장 최근 글자를 지우므로 끝에서만 넣고 빼는 스택이면 충분
        let stack = Array();

        for(const ch of str.split('')){
            if(ch !== '#'){
                stack.push(ch);
            }else if(stack.length > 0){
                // 빈 상태의 '#'은 무시해야 하므로 길이를 먼저 확인
                stack.pop();
            }
        }

        return stack.join('');
    }

    return typeText(s) === typeText(t);
};

console.log(backspaceCompare("ab#c", "ad#c"));
console.log(backspaceCompare("ab##", "c#d#"));
console.log(backspaceCompare("a#c", "b"));
console.log(backspaceCompare("y#fo##f", "y#f#o##f"));
