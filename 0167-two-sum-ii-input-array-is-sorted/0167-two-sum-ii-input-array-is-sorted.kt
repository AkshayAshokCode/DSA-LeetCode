class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var low = 0
        var high = numbers.size - 1
        
        while(low < high) {
            val sum = numbers[low] + numbers[high]

            if (sum == target) {
                return intArrayOf(low+1, high+1)
            }

            if (sum > target) {
                high = high - 1
            } else {
                low = low + 1
            }
        }
        throw IllegalArgumentException("No two sum solution") 
    }
}