class NumArray(val nums: IntArray) {
     fun prefixArray(nums: IntArray): IntArray {
        val prefArray = IntArray(nums.size + 1)
        prefArray[0] = 0
        for(i in nums.indices){
            prefArray[i+1] = prefArray[i] + nums[i]
        }
        return prefArray
    }
    fun sumRange(left: Int, right: Int): Int {
        val prefArray = prefixArray(nums)
        val sum = prefArray[right + 1] - prefArray[left]
        return sum
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * var obj = NumArray(nums)
 * var param_1 = obj.sumRange(left,right)
 */