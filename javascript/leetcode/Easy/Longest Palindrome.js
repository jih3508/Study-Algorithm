var longestPalindrome = function(s) {

    // 영문자는 ASCII 128 안에 들어가므로 Map 대신 배열로 바로 센다
    let counter = new Array(128).fill(0);

    for(const alpha of s.split('')){
        counter[alpha.charCodeAt()] += 1;
    }

    let hasOdd = false;
    let length = 0;

    for (let i = 0; i < 128; i++) {
        // 홀수 개여도 짝수만큼은 양쪽에 쓸 수 있다 (3개 -> 2개 사용)
        length += Math.floor(counter[i] / 2) * 2

        if(counter[i] % 2 === 1){
            hasOdd = true;
        }
    }

    // 가운데 자리는 하나뿐이라 홀수 글자가 몇 개든 +1은 한 번만
    return hasOdd? length + 1 : length;
};

console.log(longestPalindrome("abccccdd"));
console.log(longestPalindrome("a"));
