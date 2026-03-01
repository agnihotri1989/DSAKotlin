package com.example.dsapracticekotlin

import kotlinx.coroutines.currentCoroutineContext
import java.util.Stack

fun main() {

    println("Welcome to Practice set")

    val numarray = intArrayOf(5,9,3,1,7,2)

    val treeNodeImpl = TreeNodeImpl()
    numarray.forEach {
        treeNodeImpl.inserdata(it)
    }

    treeNodeImpl.traverTreeNode()
}

class TreeNode(val `val`:Int){
    var left:TreeNode?=null
    var right:TreeNode?=null
}

class TreeNodeImpl{

    var treenoderoot:TreeNode?=null
    fun inserdata(`val`:Int){
        val newNode = TreeNode(`val`)
        if (treenoderoot==null){
            treenoderoot = newNode
            return
        }


        var current = treenoderoot
        var prev:TreeNode?=null
        while (current!=null){
            prev = current
            if (current.`val`>`val`)
            {

                current = current.left
            }else{
                current = current.right
            }

        }
       if (prev?.`val`!! >`val`){
           prev.left = newNode

       } else{
           prev.right = newNode
       }

    }

    fun traverTreeNode(){
        val stack = Stack<TreeNode>()
        var current :TreeNode?=treenoderoot

        while (stack.isNotEmpty()){
                while (current!=null){
                stack.push(current)
                    current = current.left
                }

            current = stack.pop()
            print("${current.`val`} ")
          current = current.right
        }


    }
}







/*fun merge_k_lists(lists: ArrayList<LinkedListNode?>): LinkedListNode? {

[1, 3, 3, 4, 5, 7]



}*/












/*
fun main(){


    val list1 = arrayListOf(1,3)
    val list2 = arrayListOf(2,6)
    val list3 = arrayListOf(8,10)
    val list4 = arrayListOf(15,18)

    val intervallist = arrayListOf(list1,list2,list3,list4)



    println(mergerintervals(intervallist))
}


fun mergerintervals(intervalist:ArrayList<ArrayList<Int>>):ArrayList<ArrayList<Int>>{
    val result = ArrayList<ArrayList<Int>>()

    for (index in 0 until intervalist.size-1){

        if(intervalist[index][1]>intervalist[index+1][0]){
            val newlist = arrayListOf(
                intervalist[index][0],intervalist[index+1][1]
            )
            result.add(newlist)
        }
        else{
            val newlist = arrayListOf(
                intervalist[index+1][0],intervalist[index+1][1]
            )
            result.add(newlist)
        }
    }

    return result
}
*/



