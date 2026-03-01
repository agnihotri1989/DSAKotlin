package com.example.dsapracticekotlin.graph



fun main(){
    println("Welcome to Graph Data Structure ")


    //TODO:for eulerian cycle

    /*{
        "n": 5,
        "edges": [
        [0, 1],
        [0, 2],
        [1, 3],
        [3, 0],
        [3, 2],
        [4, 3],
        [4, 0]
        ]
    }*/
    val n = 6
    val listfoedges = arrayListOf(
        arrayListOf(0, 4),
        arrayListOf(0, 5),
        arrayListOf(1, 2),
        arrayListOf(2, 3),
        arrayListOf(3, 1),
        arrayListOf(4, 3)
    )

//    println("is list of $listfoedges has eulerian cycle ${check_if_eulerian_cycle_exists(n,listfoedges)} ")

//TODO: Eulerian path
   /* {
        "n": 4,
        "edges": [
        [0, 1],
        [1, 2],
        [1, 3],
        [2, 0],
        [3, 2]
        ]
    }*/

   /* {
        "n": 5,
        "edges": [
        [0, 3],
        [1, 2],
        [1, 3],
        [3, 2],
        [4, 1],
        [4, 2]
        ]
    }*/
    val num = 5
    val listfoedges_path = arrayListOf(
        arrayListOf(0, 3),
        arrayListOf(1, 2),
        arrayListOf(1, 3),
        arrayListOf(3, 2),
        arrayListOf(4, 1),
        arrayListOf(4, 2),
    )

    println("is list of $listfoedges has eulerian path ${check_if_eulerian_path_exists(num,listfoedges_path)} ")


}

//TODO:
/*A graph has an Eulerian cycle if and only if the following two conditions are satisfied:
1.	The graph must be connected (ignoring isolated vertices)
•	This means that every vertex with at least one edge must be reachable from any other vertex.
2.	Every vertex must have an even degree
•	The degree of a vertex is the number of edges connected to it. If every vertex has an even degree, an Eulerian cycle exists.*/


fun check_if_eulerian_cycle_exists(n: Int, edges: ArrayList<ArrayList<Int>>):Boolean{

var result = ArrayList(List(n){0})

    for (index in edges.indices){
    result[edges[index][0]]++
    result[edges[index][1]]++
    }

for (item in result){
   if(item%2!=0)
       return false
}

    return true
}


/*
Yes! An Eulerian Path in a graph is a path that visits every edge exactly once.

Conditions for an Eulerian Path:

For a directed and undirected graph, the conditions are slightly different:

1. Undirected Graph:

An Eulerian Path exists if:
•	At most two vertices have an odd degree.
•	All vertices with nonzero degree belong to a single connected component.

🔹 If no vertex has an odd degree (all have even degrees), then the graph contains an Eulerian Circuit (a closed Eulerian Path).

2. Directed Graph:

An Eulerian Path exists if:
•	At most one vertex has (out-degree = in-degree + 1). (Start vertex)
•	At most one vertex has (in-degree = out-degree + 1). (End vertex)
•	All other vertices must have equal in-degree and out-degree.
•	All vertices with nonzero degree are in one strongly connected component.

🔹 If every vertex has equal in-degree and out-degree, the graph contains an Eulerian Circuit.*/
fun check_if_eulerian_path_exists(n: Int, edges: ArrayList<ArrayList<Int>>): Boolean {
    // Write your code here.

    val result = ArrayList(List(n){0})

    for (i in 0 until edges.size){
        result[edges[i][0]]++
        result[edges[i][1]]++
    }
var oddcount =0

    for (item in result){
        if (item%2==0) oddcount++
    }

    return oddcount==0||oddcount==2
}