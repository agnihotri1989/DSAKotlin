package com.example.dsapracticekotlin.leetcodeproblems

fun main(){
    println("Welcome to Leetcode")
    twosumarray(intArrayOf(2,7,11,15),9)

 // println(lengthOfLongestSubstring("abcabcbc"))

    println(palindromenum(121,121,0,1))
}

fun twosumarray(nums:IntArray,target:Int):IntArray{

    val map = mutableMapOf<Int,Int>()

    for((index,num) in nums.withIndex()){
var remains= target-num
        if(map.containsKey(remains)){
            return intArrayOf(map[remains]!!,index)
        }
        map[num] = index
    }


    throw IllegalArgumentException("No record found")
}

fun lengthOfLongestSubstring(s: String): Int {
    val charIndexMap = mutableMapOf<Char, Int>()
    var maxLength = 0
    var start = 0


    for (end in s.indices) {
        val currentChar = s[end]
        if (charIndexMap.containsKey(currentChar) && charIndexMap[currentChar]!! >= start) {
            start = charIndexMap[currentChar]!! + 1
        }

        charIndexMap[currentChar] = end
        maxLength = maxOf(maxLength, end - start + 1)
    }

    return maxLength
}


fun palindromenum(actual:Int,x:Int,result:Int,multi:Int):Boolean{
    if (actual < 0) return false
    if(x==0){
        if(actual==result) return true
        return false
    }



    var res = result*multi+x%10
    return palindromenum(actual,x/10,res,10)
}