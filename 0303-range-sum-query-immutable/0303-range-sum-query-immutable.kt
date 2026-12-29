class NumArray(nums: IntArray) {

val prefArray = IntArray(nums.size + 1)
init{
        prefArray[0] = 0
        for(i in nums.indices){
            prefArray[i+1] = prefArray[i] + nums[i]
        }
}
    
    fun sumRange(left: Int, right: Int): Int {
        val sum = prefArray[right + 1] - prefArray[left]
        return sum
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * var obj = NumArray(nums)
 * var param_1 = obj.sumRange(left,right)
 */