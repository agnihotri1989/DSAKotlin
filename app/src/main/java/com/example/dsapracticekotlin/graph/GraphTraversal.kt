package com.example.dsapracticekotlin.graph

import java.util.LinkedList
import java.util.Queue

fun main(){
    println("Welcome to Graph traversal")

    val n = 6
    val edgelist1= arrayListOf(0, 1)
    val edgelist2= arrayListOf(0, 2)
    val edgelist3= arrayListOf(0, 4)
    val edgelist4= arrayListOf(2, 3)


    val edgelist = arrayListOf(edgelist1,edgelist2,edgelist3,edgelist4)

    BFS(n,edgelist)


}


/*
Given an undirected graph, perform a Breadth-First Search Traversal on it.
{
    "n": 6,
    "edges": [
    [0, 1],
    [0, 2],
    [0, 4],
    [2, 3]
    ]
}
Output:

[0, 1, 2, 4, 3, 5]*/

fun BFS(n:Int,alist:ArrayList<ArrayList<Int>>):ArrayList<Int>{
    val result = ArrayList<Int>()
    BFS_Traversal(n,alist)
    return result

}

fun BFS_Traversal(n:Int,alist:ArrayList<ArrayList<Int>>){
// Step 1: Create adjacency list representation of the graph
    val graph = mutableMapOf<Int, MutableList<Int>>()

// Initialize adjacency list
    for (i in 0 until n) {
        graph[i] = mutableListOf()
    }

    for ((u,v) in alist){
        graph[u]?.add(v)
        graph[v]?.add(u)
    }
    println(graph)
    val visited = mutableSetOf<Int>()
    val queue: Queue<Int> = LinkedList()
    val result = mutableListOf<Int>()
}
