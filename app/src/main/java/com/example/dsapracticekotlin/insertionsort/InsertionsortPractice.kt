package com.example.dsapracticekotlin.insertionsort


/*Insertion sort is differ from Selection and Bubble sort a Brute force algorithm
Insertion sort does not include temp variable to swap the operation
Insertion sort does not scan the whole array unlike the selection and bubble sorts do
    Insertion sort copies the value of ith index of beginning array to a temp variable and then solve the problem of i-1
and compare the operation by right shifting the element  within i-1 range that's it*/


fun main() {
    //TODO: Problem1
   val alist = arrayListOf(5, 2, 9, 1, 5, 6)
    //val alist = arrayListOf(1, 0, 1, 0, 1, 0)
    val formatproblem1 = """
        here the unsortedlist ${alist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist ${
        problem1(alist)
            .joinToString(prefix = "[", separator = ",", postfix = "]")
    }
    """.trimIndent()
     println(formatproblem1)

    //TODO: Problem2
    val llist = LinkedList()
    llist.insert(4)
    llist.insert(2)
    llist.insert(1)
    llist.insert(3)
   //llist.printLinkedList(llist.head)


   val sortedlist = llist.sortinginsertionsort()
    //llist.printLinkedList(sortedlist)


    //TODO Problem3
    val cswaplist = arrayListOf(5, 2, 9, 1, 5, 6)
    val formatproblem3 = """
        here the unsortedlist ${cswaplist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the swap counts are ${
        countswapinsertsort(cswaplist)
           
    }
    """.trimIndent()
  //  println(formatproblem3)


    //TODO Problem4
    val nearlysortedlist = arrayListOf(6, 5, 3, 2, 8, 10, 9)
    var k =3
    val formatproblem4 = """
        here the unsortedlist ${nearlysortedlist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the swap counts are ${
        nearysortedarray(nearlysortedlist,k).joinToString(prefix = "[", separator = ",", postfix = "]")

    }
    """.trimIndent()
  //  println(formatproblem4)


    //TODO Propblem5
    val list1= arrayListOf(5, 2, 9)
    val list2= arrayListOf(1, 5, 6)
    val list3= arrayListOf(3, 4, 8)
val combinelist= arrayListOf(list1,list2,list3)
    val formatproblem5 = """
        here the unsortedlist ${combinelist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the swap counts are ${
        sort2darrayinsertion_sort(combinelist).joinToString(prefix = "[", separator = ",", postfix = "]")

    }
    """.trimIndent()
   // println(formatproblem5)
}


//TODO problem1

/*
Implement Insertion Sort
Write a function to sort an array using the Insertion Sort algorithm.

Input: [5, 2, 9, 1, 5, 6]
Output: [1, 2, 5, 5, 6, 9]]*/

fun problem1(alist: ArrayList<Int>): ArrayList<Int> {

    var n = alist.size
    for (i in 0 until n) {
        var temp = alist[i]
        var red =
            i - 1  // problem size reducing to 1, let's say if n is 4 , then red 4-1=3 , so while will run for 3
        while (red >= 0 && alist[red] > temp) {// TODO: this where the problem size is scanning upto i-1 unlike upto n in bubble and selection sort
            alist[red + 1] = alist[red]
            red--
        }
        alist[red + 1] =
            temp//TODO: this insertion sort hack , where inserting the element red+1 index
    }
    return alist
}


//TODO : problem 2
/*
Sort a Linked List using Insertion Sort
Given a singly linked list, sort it using Insertion Sort.

Input: 4 -> 2 -> 1 -> 3
Output: 1 -> 2 -> 3 -> 4*/

class Node(val data: Int) {
    var next: Node? = null
}

class LinkedList {
    var head: Node? = null

    fun insert(data: Int) {
        val newNode = Node(data)
        if (head == null) {

            head = newNode
            return
        } else {
            var last = head
            while (last?.next != null)
                last = last.next

            last?.next = newNode
        }
    }

    fun printLinkedList(head:Node?) {
        var temp = head
        while (temp != null) {
            println(temp.data)
            temp = temp.next

        }

    }

    fun sortinginsertionsort() :Node?{
      if(head==null || head?.next==null) // do not execute for element of size of 1 or 0
          return head
        val dummy = Node(0) // dummy is placeholder that helps in inserting nodes
        var current = head  //4 // current starts at head

        while (current!=null){
            val next = current.next// we are going to modfy current so holding it's value at next variable type of Node
            var prev = dummy  // prev is used traversing the list and find correct position

            while(prev.next!=null && prev.next!!.data<current.data){
                prev = prev.next!!
            }
current.next = prev.next
            prev.next = current

            current = next


        }

        return dummy.next
    }


}

//TODO: Count the swaps

fun countswapinsertsort(alist:ArrayList<Int>):Int{
var swaps =0
    for(i in 1 until alist.size){
        var temp = alist[i]
        var red = i-1
        while (red >=0 && alist[red]>temp){
            swaps++
            alist[red+1] = alist[red]
            red--
        }
        alist[red+1] = temp
    }

    return swaps
}

//TODO: Problem 4
/*
Sort a Nearly Sorted Array
Given an array where each element is at most k positions away from its sorted position, use Insertion Sort to sort it efficiently.

Input: [6, 5, 3, 2, 8, 10, 9], k = 3
Output: [2, 3, 5, 6, 8, 9, 10]*/
// here maxOf(i-k,0) will return the maximum value between i-k to 0
// for e.g i=3 then maxOf(0,0) so value is 0 means loop runs till  0th index, i=4 maxOf(1,0) value is 1 means loop run till   1st index , i=5 value is 2 , means loop run till  2nd index
fun nearysortedarray(alist:ArrayList<Int>, k:Int):ArrayList<Int>{
    for(i in 1 until alist.size){
        var temp = alist[i]
        var red = i-1
        while (red>= maxOf(i-k,0) && alist[red]>temp){
            alist[red+1] = alist[red]
            red--
        }
        alist[red+1] = temp
    }

    return alist
}

//TODO: Problem5
/*
Sort a 2D Array using Insertion Sort
Given a 2D array, sort each row using Insertion Sort.

Input:

Copy
[
[5, 2, 9],
[1, 5, 6],
[3, 4, 8]
]
Output:

Copy
[
[2, 5, 9],
[1, 5, 6],
[3, 4, 8]
]*/

fun sort2darrayinsertion_sort(alist:ArrayList<ArrayList<Int>>):ArrayList<ArrayList<Int>>{

    for(i in 0 until alist.size){

    for(j in 1 until alist[i].size){
        var temp = alist[i][j]
        var red = j-1
        while (red>=0 && alist[i][red]>temp){
            alist[i][red+1] = alist[i][red]
            red--
        }
        alist[i][red+1] = temp
    }

    }



    return alist
}

//TODO problem 6
/*
Sort a Binary Array
Given a binary array (containing only 0s and 1s), use Insertion Sort to sort it.

Input: [1, 0, 1, 0, 1, 0]
Output: [0, 0, 0, 1, 1, 1]*/

//TODO: use problem1 to print the output
fun binaryarraySort(alist:ArrayList<Int>):ArrayList<Int>{

    var n = alist.size
    for (i in 0 until n) {
        var temp = alist[i]
        var red =
            i - 1  // problem size reducing to 1, let's say if n is 4 , then red 4-1=3 , so while will run for 3
        while (red >= 0 && alist[red] > temp) {// TODO: this where the problem size is scanning upto i-1 unlike upto n in bubble and selection sort
            alist[red + 1] = alist[red]
            red--
        }
        alist[red + 1] =
            temp//TODO: this insertion sort hack , where inserting the element red+1 index
    }
    return alist

}