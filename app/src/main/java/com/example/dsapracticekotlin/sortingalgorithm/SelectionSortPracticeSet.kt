package com.example.dsapracticekotlin.sortingalgorithm


val aliceempl = Employee("Alice",25)
val bobempl = Employee("Bob",22)
val charlieempl = Employee("Charlie",30)
val combineemplist = arrayListOf(aliceempl,bobempl,charlieempl)


fun main() {
  val alist = arrayListOf(64, 25, 12, 22, 11)
val slist = arrayListOf("banana", "apple", "cherry", "date")
    val countswaplist = arrayListOf(29, 10, 14, 37, 13)
    val sortdescordrlist = arrayListOf(5, 3, 8, 1, 2)
val kthelemtlist = arrayListOf(7, 10, 4, 3, 20, 15)
val list1 = arrayListOf(3, 4, 2)
val list2 = arrayListOf(1, 7, 6)
val list3 = arrayListOf(5, 0, 9)
val combinelist = arrayListOf(list1,list2,list3)



    val partialsortedlist = arrayListOf(1, 2, 3, 4, 5, 0)

    //TODO Problem1
    var formatproblem1 ="""
        the unsorted list is-> ${alist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        and the sorted list is-> ${problem1(alist).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
    //println(formatproblem1)
    //TODO Problem2
    var formatproblem2 ="""
        the unsorted list is-> ${slist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        and the sorted list is-> ${problem2(slist).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
  //  println(formatproblem2)
    //TODO: Problem3
    var formatproblem3 ="""
        the unsorted list is-> ${countswaplist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        and the count swap is-> ${problem3(countswaplist)}
    """.trimIndent()
    //println(formatproblem3)
    //TODO Problem4
    var formatproblem4 ="""
        the unsorted list is-> ${sortdescordrlist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        and the sorted list is-> ${problem4(sortdescordrlist).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
   // println(formatproblem4)
    //TODO Problem5
    val k=3
    var formatproblem5 ="""
        the unsorted list is-> ${kthelemtlist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        and the kth element is-> ${findthekthelement(kthelemtlist,k)}
    """.trimIndent()
  //  println(formatproblem5)
    //TODO Problem 6
    val columnsort=1
    var formatproblem6 ="""
        the unsorted 2d list is-> ${combinelist.joinToString(prefix = "[", separator = ",", postfix = "]")}
       and the sorted 2d list is-> ${sort2dArray(combinelist,columnsort).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
    //println(formatproblem6)

    //TODO Problem 7
    var formatproblem7 ="""
        the unsorted 2d list is-> ${combineemplist.joinToString(prefix = "[", separator = ",", postfix = "]")}
       and the sorted 2d list is-> ${sortarrayofobject(combineemplist).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
   // println(formatproblem7)


    //TODO Problem 7
    var formatproblem8 ="""
        the paritalsorted list is-> ${partialsortedlist.joinToString(prefix = "[", separator = ",", postfix = "]")}
       and the sorted 2d list is-> ${optimizeforpartialSort(partialsortedlist).joinToString(prefix = "[",separator = ",",postfix = "]")}
    """.trimIndent()
   //  println(formatproblem8)



    val list = LinkedList()
    list.append(5)
    list.append(3)
    list.append(8)
    list.append(1)
    list.append(2)

    println("Original List:")
   // list.printNodes()
    list.selectionSortLinkedList(list)
    list.printNodes()

}
//TODO: Problem 1
/*Implement Selection Sort
Write a function to sort an array of integers using the Selection Sort algorithm.

Input: [64, 25, 12, 22, 11]
Output: [11, 12, 22, 25, 64]*/

fun problem1(alist:ArrayList<Int>):ArrayList<Int>{
    val n = alist.size
    for(i in 0..n-1){
        var minindex = i
        for(red in i+1..n-1){
            if(alist[red]<alist[minindex])
                minindex = red
        }
if(minindex!=1)
        alist[i] = alist[minindex].also { alist[minindex] = alist[i] }

    }


    return alist
}

//TODO: Problem 1
/*Sort Strings Using Selection Sort
Modify the Selection Sort algorithm to sort an array of strings in lexicographical (dictionary) order.

Input: ["banana", "apple", "cherry", "date"]
Output: ["apple", "banana", "cherry", "date"]*/
fun problem2(slist:ArrayList<String>):ArrayList<String>{
    val n = slist.size
    for(i in 0..n-1){
        var minindex = i
        for(red in i+1..n-1){
            if(slist[red]<slist[minindex])
                minindex = red
        }

        slist[i] = slist[minindex].also { slist[minindex] = slist[i] }

    }


    return slist
}


//TODO: Problem3
/*Implement Selection Sort and count the number of swaps performed during the sorting process.

Input: [29, 10, 14, 37, 13]
Output: Sorted Array: [10, 13, 14, 29, 37], Swaps: 4*/
fun problem3(alist:ArrayList<Int>):Int{
    val n = alist.size
    var swaps = 0
    for (i in 0 until n - 1) { // Fix: Use `until` to exclude `n-1`
        var minindex = i
        for (red in i + 1 until n) {
            if (alist[red] < alist[minindex]) {
                swaps++
                minindex = red
            }
        }
        if (minindex != i) {

            alist[i] = alist[minindex].also { alist[minindex] = alist[i] }
        }
    }
    return swaps
}

//TODO Problem4
/*Modify the Selection Sort algorithm to sort an array in descending order.

Input: [5, 3, 8, 1, 2]
Output: [8, 5, 3, 2, 1]*/
fun problem4(alist:ArrayList<Int>):ArrayList<Int>{
    val n = alist.size
    for(i in 0..n-1){
        var minindex = i
        for(red in i+1..n-1){
            if(alist[red]>alist[minindex])
                minindex = red
        }
        if(minindex!=1)
            alist[i] = alist[minindex].also { alist[minindex] = alist[i] }

    }


    return alist
}

//TODO: Problem5
/*Find the k-th Smallest Element
Use the Selection Sort approach to find the k-th smallest element in an array without fully sorting the array.

Input: [7, 10, 4, 3, 20, 15], k = 3
Output: 7*/
fun findthekthelement(alist:ArrayList<Int>,k:Int):Int{

    val n = alist.size
    for(i in 0..n-1){
        var minindex = i
        for(red in i+1..n-1){
            if(alist[red]<alist[minindex])
                minindex = red
        }
        if(minindex!=1)
            alist[i] = alist[minindex].also { alist[minindex] = alist[i] }

    }


    return alist[k-1]
}

//TODO: Problem6

/*Given a 2D array, sort it by a specific column using Selection Sort.

Input:

Copy
[[3, 4, 2],
[1, 7, 6],
[5, 0, 9]]
Column to Sort: 1
Output:

Copy
[[5, 0, 9],
[3, 4, 2],
[1, 7, 6]]*/
fun sort2dArray(presenting2dlist:ArrayList<ArrayList<Int>>, columnsort:Int):ArrayList<ArrayList<Int>>{
    val n = presenting2dlist.size
    for(i in 0..n-1){
        var minindex = i
        for(red in i+1..n-1){
            if(presenting2dlist[red][columnsort]<presenting2dlist[minindex][columnsort])
                minindex = red
        }
        if(minindex!=1)
            presenting2dlist[i] = presenting2dlist[minindex].also { presenting2dlist[minindex] = presenting2dlist[i] }

    }





    return presenting2dlist
}

//TODO: Problem7
/*Sort an Array of Objects
Use Selection Sort to sort an array of objects based on a specific property (e.g., sort an array of students by their age).

Input:

Copy
[
{ name: "Alice", age: 25 },
{ name: "Bob", age: 22 },
{ name: "Charlie", age: 30 }
]
Output:

Copy
[
{ name: "Bob", age: 22 },
{ name: "Alice", age: 25 },
{ name: "Charlie", age: 30 }
]*/
data class Employee(val name:String, val age:Int)
fun sortarrayofobject(alist:ArrayList<Employee>):ArrayList<Employee>{
val n = alist.size
    for(i in 0 until n){

        var minindex = i
        for(red in i+1 until n-1){
            if(alist[red].age<alist[minindex].age)
                minindex = red
        }

        if(minindex!=i)
            alist[i] = alist[minindex].also { alist[minindex] = alist[i]}
    }
    return alist
}



//TODO problem 8
/*Optimize Selection Sort for Partially Sorted Arrays
Modify the Selection Sort algorithm to optimize it for partially sorted arrays. Add a check to skip unnecessary passes if the array is already sorted.

Input: [1, 2, 3, 4, 5, 0]
Output: [0, 1, 2, 3, 4, 5]*/

fun optimizeforpartialSort(psalist:ArrayList<Int>):ArrayList<Int>{
    val n = psalist.size


    for(i in 0 until n-1){
        var minindex=i
        var isSorted= true

        for(red in i+1 until n){
            if(psalist[red]<psalist[minindex])
            {
                minindex = red
            }
            if(psalist[red]<psalist[red-1]){
                isSorted = false
            }
        }

        if(isSorted) break

        psalist[i] = psalist[minindex].also { psalist[minindex] = psalist[i] }
    }
    return psalist
}

//TODO: problem9
/*Selection Sort for Linked Lists
Implement Selection Sort for a singly linked list. You are only allowed to swap values, not nodes.

Input: 5 -> 3 -> 8 -> 1 -> 2
Output: 1 -> 2 -> 3 -> 5 -> 8*/

class Node(var data:Int){
    var next:Node?=null
}

class LinkedList{
    var head:Node?=null

    fun append(data: Int){
        var newNode = Node(data)
        if(head==null){
            head = newNode
            return
        }

        var last = head
        while (last?.next!=null){
            last = last.next
        }
        last?.next = newNode
    }

    fun printNodes(){
        var temp = head

        while (temp!=null){
            println("data is ${temp.data}")
            temp = temp.next
        }

    }

    fun selectionSortLinkedList(linklist:LinkedList):LinkedList{
        var current = head
        while (current!=null){
            var minnode = current
            var nextnode = current.next

            while (nextnode!=null){
                if(nextnode.data<minnode!!.data){
                    minnode = nextnode
                }
                nextnode = nextnode.next
            }
if(minnode!=current)
            minnode?.data = current.data.also { current!!.data = minnode!!.data }

            current = current.next
        }


        return linklist
    }
}


//TODO : for later practices
/*Hybrid Sorting Algorithm
Combine Selection Sort with another sorting algorithm (e.g., Bubble Sort or Insertion Sort) to create a hybrid sorting algorithm. Explain why this hybrid approach might be useful.
Theoretical Questions
What is the time complexity of Selection Sort in the best, worst, and average cases?

Why is Selection Sort not stable? Can you modify it to make it stable?

What are the advantages and disadvantages of Selection Sort compared to other sorting algorithms like Quick Sort or Merge Sort?

In what scenarios would Selection Sort be a good choice for sorting?*/
