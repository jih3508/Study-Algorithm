var merge = function(nums1, m, nums2, n) {

    let [i, j] = [m - 1, n - 1]

    // 빈칸이 뒤에 있으므로 큰 값부터 뒤에서 채운다
    // 남은 빈칸 수는 항상 j + 1개라 안 읽은 nums1 값을 덮어쓰지 않음
    // nums2가 끝나면 남은 nums1 값은 이미 제자리라 j만 검사
    for (let k = m + n - 1; j >= 0; k--) {
        if(i >= 0 && nums1[i] > nums2[j]){
            nums1[k] = nums1[i--];
        }else{
            nums1[k] = nums2[j--];
        }
    }

};

merge([1, 2, 3, 0, 0, 0], 3, [2, 5, 6], 3);
merge([1], 1, [], 0);
merge([0], 0, [1], 1);
