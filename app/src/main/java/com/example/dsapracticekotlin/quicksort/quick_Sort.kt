package com.example.dsapracticekotlin.quicksort


import java.util.Collections
import java.util.Random

fun main(){
    println("welcome to practice set")
   /* 5, 8, 3, 9, 4, 1, 7
    1, 3, 4, 5, 7, 8, 9*/
//    val unsortedlist = arrayListOf(64, 25, 12, 22, 11)
    val unsortedlist = arrayListOf(4, 2, 8, 7, 1, 3, 5, 6)
//println(quick_sort(unsortedlist,0,unsortedlist.size-1))
println(quick_sort(unsortedlist))
   // println(newwayQuickSort(unsortedlist))
    //   println(mergerSort(unsortedlist))
}

fun mergerSort(unsortedlist:ArrayList<Int>):ArrayList<Int>
{
    if(unsortedlist.size<=1) return unsortedlist
    val mid = unsortedlist.size/2

    val left  = mergerSort(ArrayList(unsortedlist.subList(0,mid)))
    val right  = mergerSort(ArrayList(unsortedlist.subList(mid,unsortedlist.size)))

    return merge(left,right)
}

fun merge(left:ArrayList<Int>,right:ArrayList<Int>):ArrayList<Int>{

    val auxarray = arrayListOf<Int>()
    var i=0
    var j=0
    while (i<left.size && j<right.size){
        if(left[i]<=right[j]){
            auxarray.add(left[i])
            i++
        }else{
            auxarray.add(right[j])
            j++
        }

    }

    while (i<left.size){
        auxarray.add(left[i])
        i++
    }

    while (j<right.size){
        auxarray.add(right[j])
        j++
    }
    return auxarray
}

fun quick_sort(alist:ArrayList<Int>,start:Int,end:Int):ArrayList<Int>{
    //TODO: Quick Sort using Lomuto's partition
    if(start<end){
        val partitionindex =lomutopartition(alist,start,end)
        quick_sort(alist,start,partitionindex-1)
        quick_sort(alist,partitionindex+1,end)
    }
    return alist
}


fun lomutopartition(alist:ArrayList<Int>,start:Int,end:Int):Int{
//    val randomIndex: Int = start + Random().nextInt(end - start + 1)
//    Collections.swap(alist, randomIndex, end)
    var pivot = alist[end]// choose the last element as pivot
    var pivotindex = start-1 // this element needs to return

    for (i in start until end){
        if(alist[i]<=pivot){
            pivotindex++
            alist[i] = alist[pivotindex].also { alist[pivotindex]= alist[i] }

        }
    }

    alist[end] = alist[pivotindex+1].also { alist[pivotindex+1]= alist[end] }

    return pivotindex+1


}



fun newwayQuickSort(arr: ArrayList<Int>):ArrayList<Int>{
    if (arr.size<=1) return arr
    val pivot = arr[0]
    val leftarray = arrayListOf<Int>()
    val rightarray = arrayListOf<Int>()
    for (i in 1 until arr.size){
        if(arr[i]<pivot)
            leftarray.add(arr[i])
        else
            rightarray.add(arr[i])
    }

    val retainlist =ArrayList(newwayQuickSort(leftarray) + pivot + newwayQuickSort(rightarray))
    return retainlist

}

fun quick_sort(arr: ArrayList<Int>): ArrayList<Int> {
    // Write your code here.
    return quicksort(arr,0,arr.size-1)
}


fun quicksort(arr:ArrayList<Int>, low :Int, high:Int):ArrayList<Int>{
    if(low<high){
        val partitionindex = hoarespartitionIndex(arr,low,high)
        quicksort(arr,low,partitionindex)
        quicksort(arr,partitionindex+1,high)
    }
    return arr

}


fun hoarespartitionIndex(arr:ArrayList<Int>, low :Int, high:Int):Int{

   /* // Step 1: Choose a random index
    val pivotIndex = (low..high).random()
    // Step 2: Swap the pivot with the last element
    val pivot = arr[pivotIndex]
    arr[pivotIndex] = arr[high]
    arr[high] = pivot*/
val pivot = arr[low]
    var i = low - 1
    var j = high + 1

    while(true){
        do{i++}while(arr[i]<pivot)
        do(j--)while(arr[j]>pivot)
        if(i>=j) return j

        val temp = arr[i]
        arr[i]= arr[j]
        arr[j] = temp
    }
}
