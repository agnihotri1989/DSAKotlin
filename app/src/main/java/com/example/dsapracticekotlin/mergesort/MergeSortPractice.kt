package com.example.dsapracticekotlin.mergesort

import com.example.dsapracticekotlin.insertionsort.problem1

fun main() {


    //TODO Problem1
    //val alist = arrayListOf(38, 27, 43, 3, 9, 82, 10)
   val alist = arrayListOf(5, 8, 3, 9, 4, 1, 7)

//    println(alist.subList(0,3))
//    println(alist.subList(3,7))

    val formatproblem1 = """
        here the unsortedlist ${alist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist ${
        mergesortlist(alist)
            .joinToString(prefix = "[", separator = ",", postfix = "]")
    }
    """.trimIndent()
    //println(formatproblem1)

    val countingsort = arrayListOf(4000,0,-4000)
    //println(counting_sort(countingsort))


    val radixsort = arrayListOf(5, 8, 3, 9, 4, 1, 7)

    println(radixSort(radixsort))
}


//TODO: Problem1
/*
Basic Implementation of Merge Sort
Write a function to implement the Merge Sort algorithm to sort an array of integers in ascending order.

Input: [38, 27, 43, 3, 9, 82, 10]
Output: [3, 9, 10, 27, 38, 43, 82]*/

fun mergesortlist(alist: ArrayList<Int>): ArrayList<Int> {
    if (alist.size <= 1) return alist

    var mid = alist.size / 2
    var left = mergesortlist(ArrayList(alist.subList(0, mid)))

    var right = mergesortlist(ArrayList(alist.subList(mid, alist.size)))
    return merge(left, right)

}

fun merge(left: ArrayList<Int>, right: ArrayList<Int>): ArrayList<Int> {
    val auxarray = arrayListOf<Int>()

    var i = 0
    var j = 0
    while (i < left.size && j < right.size) {
        if (left[i] <= right[j]) {
            auxarray.add(left[i])
            i++
        } else if (left[i] > right[j]) {
            auxarray.add(right[j])
            j++
        }

    }

    //TODO gather phase

    while (i < left.size) {
        auxarray.add(left[i])
        i++
    }
    while (j < right.size) {
        auxarray.add(right[j])
        j++
    }
    return auxarray
}


fun countingsort(alist: ArrayList<Int>): ArrayList<Int> {

var min = alist[0]
    var max = alist[0]
    for(item in alist){
        if(item <min){
            min = item
        }
        if(item>max){
            max = item
        }
    }

//    println("min is $min and max is $max")
    val aux = IntArray(max - min + 1)

    for (value in alist) {
        //println(value)
        aux[value - min]++
    }



    val combinearray = ArrayList<Int>()
    for (i in min until aux.size) {
        if (aux[i] != 0) {
            for (j in min until aux[i])
                combinearray.add(i)
        }
    }
    return combinearray
}


fun counting_sort(arr: ArrayList<Int>): ArrayList<Int> {
    // Write your code here.

    var min = arr[0]
    var max = arr[0]

    for (item in arr) {
        if(min > item) {
            min = item
        }
    }

    for (item in arr) {
        if(max < item) {
            max = item
        }
    }

    println("max = $max")
    println("min = $min")

    val aux = IntArray(max - min + 1)

    for (value in arr) {

        aux[value - min]++
    }

    val arr2 = arrayListOf<Int>()

    for ((index, value) in aux.withIndex()) {



 var j= value
        while (j>0){
            arr2.add(index+min)
            j--
        }

    }


    return arr2
}


fun radixSort(arr:ArrayList<Int>):ArrayList<Int>{

    val mask = ((1 shl 8) - 1) shl (8 * 0)

    println(mask)
/*val max = alist.maxOrNull() ?: return alist

    var inPlace =1

    while (max/inPlace>0){
        countingsort(alist,inPlace)
        inPlace*=10
    }*/
    val output = IntArray(arr.size)

    for (i in 0..3) {
        val freq = IntArray(256 + 9)

        val mask = ((1 shl 8) - 1) shl (8 * i)

        arr.forEach { number ->
            val bucket = ((number and mask) shr (8 * i)) + 9
            freq[bucket]++
        }

        for (j in 1..freq.lastIndex) {
            freq[j] += freq[j - 1]
        }

        for (j in arr.lastIndex downTo 0) {
            val number = arr[j]
            val bucket = ((number and mask) shr (8 * i)) + 9
            output[freq[bucket] - 1] = number
            freq[bucket]--
        }

        output.forEachIndexed { index, number ->
            arr[index] = number
        }
    }

    return arr
}

fun countingsort(alist:ArrayList<Int>,inPlace:Int){
    val output = IntArray(alist.size)
    val count = IntArray(10)

    for(i in alist.indices){
        val digit = (alist[i]/inPlace)%10
        count[digit]++

    }

    println(count.joinToString(prefix = "[", separator = ",", postfix = "]"))
    for (i in 1 until 10) {
        count[i] += count[i - 1]
    }

    for(i in alist.size-1 downTo 0){
        val digit = (alist[i]/inPlace)%10
        output[--count[digit]] = alist[i]

    }

    for(i in alist.indices){
        alist[i] = output[i]
    }

    println(count.joinToString(prefix = "[", separator = ",", postfix = "]"))

}

