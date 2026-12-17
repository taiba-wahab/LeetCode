class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0;
        int j = numbers.length - 1;
        int[] answer = new int[2];
        answer[0] = -1;
        answer[1] = -1;
        while(i < j) {
            if(numbers[i] + numbers[j] == target) {
                answer[0] = i + 1;
                answer[1] = j + 1;
                break;
            }
            else {
                if(numbers[i] + numbers[j] < target) i++;
                else j--;
            }
        }
        return answer;
    }
}