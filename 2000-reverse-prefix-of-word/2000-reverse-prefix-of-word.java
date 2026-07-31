class Solution {
    public String reversePrefix(String word, char ch) {
        char[] arr = word.toCharArray();
        int right = 0;
        while (right < arr.length && arr[right] != ch) {
            right++;
        }
        if (right == arr.length) {
            return word;
        }
        reverse(0, right, arr);
        return new String(arr);
    }

    private void reverse(int left, int right, char[] arr) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}