package com.example.dsapracticekotlin.heapsort

import java.util.PriorityQueue


fun main() {
    val arr = arrayListOf(5, 8, 3, 9, 4, 1, 7)
    println("Original Array: ${arr.joinToString(", ")}")

    val sortedArr = minHeapSort(arr)

    println("Sorted Array: ${sortedArr.joinToString(", ")}")
}

fun minHeapSort(arr: ArrayList<Int>): List<Int> {
    val minHeap = PriorityQueue(arr) // Kotlin’s Min-Heap
    val sortedList = mutableListOf<Int>()

    while (minHeap.isNotEmpty()) {
        sortedList.add(minHeap.poll()) // Extract min element
    }

    return sortedList
}
/*fun main() {
    val arr = arrayListOf(5, 8, 3, 9, 4, 1, 7)
    println("Original Array: ${arr.joinToString(", ")}")

    heap_sort(arr)

    println("Sorted Array: ${arr.joinToString(", ")}")
}

fun heap_sort(arr: ArrayList<Int>): ArrayList<Int> {
    val n = arr.size
    for (i in n / 2 - 1 downTo 0) {
        heapify(arr, n, i)
    }

    for (i in n - 1 downTo 1) {  // Change order of extraction
        arr[0] = arr[i].also { arr[i] = arr[0] }
        heapify(arr, i, 0) // Reduce heap size from the end
    }
    arr.reverse()
    return arr
}

fun heapify(arr: ArrayList<Int>, heapSize: Int, rootIndex: Int) {
    var smallest = rootIndex
    val leftChild = 2 * rootIndex + 1
    val rightChild = 2 * rootIndex + 2

    if (leftChild < heapSize && arr[leftChild] < arr[smallest]) {
        smallest = leftChild
    }
    if (rightChild < heapSize && arr[rightChild] < arr[smallest]) {
        smallest = rightChild
    }
    if (smallest != rootIndex) {
        arr[smallest] = arr[rootIndex].also { arr[rootIndex] = arr[smallest] }
        heapify(arr, heapSize, smallest)
    }
}*/

/*fun heapify(arr: ArrayList<Int>, heapSize:Int, rootindex:Int){
    var largest = rootindex
    var leftChild = 2 * rootindex+1
    var rightChild = 2 * rootindex+2

    if(leftChild<heapSize && arr[leftChild]>arr[largest]){
        largest = leftChild
    }
    if(rightChild<heapSize && arr[rightChild]>arr[largest]){
        largest = rightChild
    }
    if(largest!=rootindex){
        arr[largest] = arr[rootindex].also { arr[rootindex] = arr[largest] }
        heapify(arr,heapSize,largest)
    }
}*/

/*fun heapSort(arr: IntArray) {
    val n = arr.size

    // Build max heap
    for (i in n / 2 - 1 downTo 0) {
        heapify(arr, n, i)
    }

    // Extract elements from heap one by one
    for (i in n - 1 downTo 1) {
        // Swap root with the last element
        arr[0] = arr[i].also { arr[i] = arr[0] }

        // Call max heapify on the reduced heap
        heapify(arr, i, 0)
    }
}

fun heapify(arr: IntArray, n: Int, i: Int) {
    var largest = i // Initialize largest as root
    val left = 2 * i + 1
    val right = 2 * i + 2

    // If left child is larger than root
    if (left < n && arr[left] > arr[largest]) {
        largest = left
    }

    // If right child is larger than largest so far
    if (right < n && arr[right] > arr[largest]) {
        largest = right
    }

    // If largest is not root
    if (largest != i) {
        arr[i] = arr[largest].also { arr[largest] = arr[i] }

        // Recursively heapify the affected sub-tree
        heapify(arr, n, largest)
    }
}

fun main() {
    val arr = intArrayOf(75, 76, 65, 87, 87)
    println("Original array: ${arr.joinToString(", ")}")

    heapSort(arr)

    println("Sorted array: ${arr.joinToString(", ")}")
}*/

