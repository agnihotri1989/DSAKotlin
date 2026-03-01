package com.example.dsapracticekotlin.trees.bst

import java.util.Queue

fun main(){
    println("Welcome to tree structure which has more than two children")
    val root = NaryTreeNode(44)
    val child1 = NaryTreeNode(17)
    val child2 = NaryTreeNode(88)
    val child3 = NaryTreeNode(8)
    val child4 = NaryTreeNode(32)
    root.addChild(child1)
    root.addChild(child2)
    root.addChild(child3)
    root.addChild(child4)

   // bfsLevelOrder(root)
   // dfsPreorder(root)
   dfsInorder(root)
  // dfspostorder(root)
}


class NaryTreeNode<T>( val value:T){
    val children:MutableList<NaryTreeNode<T>> = mutableListOf()

    fun addChild(child:NaryTreeNode<T>){
        children.add(child)
    }
}

fun <T>dfspostorder(root:NaryTreeNode<T>){
    if(root==null) return

    for (child in root.children){
        dfspostorder(child)
    }
    println("${root.value}")
}
fun <T>dfsInorder(root:NaryTreeNode<T>){
if(root==null) return
    val mid = root.children.size/2
    for(i in 0 until mid){
        dfsInorder(root.children[i])
    }
    println("${root.value}")
    for(i in mid until root.children.size){
        dfsInorder(root.children[i])
    }
}
fun <T>dfsPreorder(root:NaryTreeNode<T>){
    if(root==null) return
    println("${root.value}")
    for (child in root.children){
        dfsPreorder(child)
    }

}


fun <T> bfsLevelOrder(root:NaryTreeNode<T>){
    if(root==null) return
val queue:ArrayDeque<NaryTreeNode<T>> = ArrayDeque()

    queue.add(root)
    while (queue.isNotEmpty()){
        val node = queue.removeFirst()
        println("${node.value} ")

queue.addAll(node.children)
    }

}