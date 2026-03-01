package com.example.dsapracticekotlin.bubblesort

import com.example.dsapracticekotlin.sortingalgorithm.Employee
import com.example.dsapracticekotlin.sortingalgorithm.combineemplist

fun main(){


    //TODO: Problem1
    val alist = arrayListOf(5, 3, 8, 4, 6)
    val formatproblem1 ="""
        here the unsortedlist ${alist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist ${problem1(alist).joinToString(prefix = "[", separator = ",", postfix = "]")}
    """.trimIndent()
  //println(formatproblem1)

    //TODO: Problem2
    val swaplist = arrayListOf(6, 4, 1, 5, 2)
    val formatproblem2 ="""
        here the unsortedlist ${swaplist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the swap ${problem2(swaplist)}
    """.trimIndent()
  //  println(formatproblem2)

    //TODO: Problem3ƒ
    val slist = arrayListOf("banana", "apple", "cherry", "date")
    val formatproblem3 ="""
        here the unsortedlist ${slist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the swap ${problem3(slist)}
    """.trimIndent()
   // println(formatproblem3)

    //TODO: Problem4
    val numbpasslist = arrayListOf(1, 2, 3 , 4, 5)
    val formatproblem4 ="""
        here the unsortedlist ${numbpasslist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the number of pass ${problem4(numbpasslist)}
    """.trimIndent()
    //println(formatproblem4)

    //TODO: problem5
    val list1 = arrayListOf(3, 4)
    val list2 = arrayListOf(1, 2)
    val list3 = arrayListOf(3, 2)
    val list4 = arrayListOf(1, 4)
    val combinelist = arrayListOf(list1,list2,list3,list4)

    val formatproblem5 ="""
        here the unsortedlist ${combinelist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist of 2d ${problem5(combinelist)}
    """.trimIndent()
  //  println(formatproblem5)

    //TODO: problem6
    val sortevenoddlist = arrayListOf(5, 3, 8, 4, 6, 2)
    val formatproblem6 ="""
        here the unsortedlist ${sortevenoddlist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist of 2d ${sortevenoddindicesarray(sortevenoddlist)}
    """.trimIndent()
    //println(formatproblem6)

    //TODO: problem 7

    val formatproblem7 ="""
        here the unsortedlist ${combineemplist.joinToString(prefix = "[", separator = ",", postfix = "]")}
        
        and the sortedlist of 2d ${sortarrayofobejcts(combineemplist)}
    """.trimIndent()
    println(formatproblem7)



}


//TODO: Problem 1
/*
Implement Bubble Sort
Write a function to sort an array of integers using Bubble Sort.

Input: [5, 3, 8, 4, 6]
Output: [3, 4, 5, 6, 8]*/

fun problem1(alist:ArrayList<Int>):ArrayList<Int>{
    val n = alist.size

    for(i in 0 until  n-1){

        for(red in n-1 downTo   i+1){

            if(alist[red-1]>alist[red]){

                alist[red] = alist[red-1].also { alist[red-1]=alist[red] }
            }
        }
    }


    return alist
}


//TODO: Problem2
/*
Count the Number of Swaps
Modify the Bubble Sort algorithm to count the number of swaps required to sort the array.

Input: [6, 4, 1, 5, 2]
Output: 8 (Number of swaps)*/

fun problem2(alist:ArrayList<Int>):Int{
    val n = alist.size
var swap=0
    for(i in 0 until  n-1){

        for(red in n-1 downTo   i+1){

            if(alist[red-1]>alist[red]){
swap++
                alist[red] = alist[red-1].also { alist[red-1]=alist[red] }
            }
        }
    }
    return swap
}


//TODO: problem 3
/*
Sort Strings Using Bubble Sort
Use Bubble Sort to sort an array of strings in lexicographical (dictionary) order.

Input: ["banana", "apple", "cherry", "date"]
Output: ["apple", "banana", "cherry", "date"]*/
fun problem3(alist: ArrayList<String>):ArrayList<String>{
    val n = alist.size

    for(i in 0 until  n-1){

        for(red in n-1 downTo   i+1){

            if(alist[red-1]>alist[red]){

                alist[red] = alist[red-1].also { alist[red-1]=alist[red] }
            }
        }
    }


    return alist

}

//TODO: problem 4
/*
Optimized Bubble Sort
Implement an optimized version of Bubble Sort that stops early if the array becomes sorted before completing all passes.

Input: [1, 2, 3, 4, 5]
Output: [1, 2, 3, 4, 5] (No swaps after the first pass)*/

fun problem4(alist:ArrayList<Int>):Int{

    val n = alist.size
var isSorted = true
    var numberofpass =0
    for(i in 0 until  n-1){

        for(red in n-1 downTo   i+1){

            if(alist[red-1]>alist[red]){
                numberofpass++
isSorted = false
                alist[red] = alist[red-1].also { alist[red-1]=alist[red] }
            }
        }

        if(isSorted) break
    }
    return numberofpass
}


//TODO: Problem5
/*
Sort a 2D Array
Use Bubble Sort to sort a 2D array based on the first column. If the first column values are the same, sort based on the second column.

Input: [[3, 4], [1, 2], [3, 2], [1, 4]]
Output: [[1, 2], [1, 4], [3, 2], [3, 4]]*/

fun problem5(alist:ArrayList<ArrayList<Int>>):ArrayList<ArrayList<Int>>{
    val n = alist.size

    for(i in 0 until  n-1){

        for(red in n-1 downTo   i+1){

            if(alist[red-1][0]>alist[red][0] || (alist[red-1][0]==alist[red][0] && alist[red-1][1]>alist[red][1])){

                alist[red] = alist[red-1].also { alist[red-1]=alist[red] }



            }
        }
    }
    return alist
}

//TODO: problem6
/*
Sort Even and Odd Indices Separately
Sort the elements at even indices in ascending order and the elements at odd indices in descending order using Bubble Sort.

Input: [5, 3, 8, 4, 6, 2]
Output: [5, 4, 6, 3, 8, 2]
(Even indices: [5, 6, 8], Odd indices: [4, 3, 2])*/
fun sortevenoddindicesarray(alist: ArrayList<Int>):ArrayList<Int>{
    val n = alist.size
for(i in 0 until n-1){
    for(red in n-1 downTo i+1){
        if(red%2==1 && red>1){
            if(alist[red-2]<alist[red])
                alist[red] = alist[red-2].also { alist[red-2]=alist[red] }
        }else if(red%2==0 && red>0)
            if(alist[red-2]>alist[red])
                alist[red] = alist[red-2].also { alist[red-2]=alist[red] }

    }
}

    return alist
}

//TODO: problem 7
/*
Sort an Array of Objects
Use Bubble Sort to sort an array of objects based on a specific property (e.g., age).
Input
[
{"name": "Alice", "age": 25},
{"name": "Bob", "age": 20},
{"name": "Charlie", "age": 30}
]
Output
[
{"name": "Bob", "age": 20},
{"name": "Alice", "age": 25},
{"name": "Charlie", "age": 30}
]*/


fun sortarrayofobejcts(aobjlist:ArrayList<Employee>):ArrayList<Employee>{

    val n = aobjlist.size
    for(i in 0 until n){
        for(red in n-1 downTo  i+1){
            if(aobjlist[red-1].age>aobjlist[red].age)
                aobjlist[red] = aobjlist[red-1].also { aobjlist[red-1] = aobjlist[red] }
        }
    }


    return aobjlist
}