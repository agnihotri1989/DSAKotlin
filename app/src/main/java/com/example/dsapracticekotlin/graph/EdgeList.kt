package com.example.dsapracticekotlin.graph

import java.util.Hashtable


fun main(){
    println("Welcome to Edgelist Graphs")

    val list = arrayListOf(
        arrayListOf(0, 1),
        arrayListOf(1, 2),
        arrayListOf(2, 3),
        )
    //println("Number of vertices are ${countnumber_of_vertices(list)}")
//    println("Number of edges are ${count_of_edgelist(list)}")

    val pair = Pair(1,2)
//    println(pair.first)
//    println(pair.second)


    val nvertices = 5
    val edgelist1= arrayListOf(0, 1)
    val edgelist2= arrayListOf(1, 4)
    val edgelist3= arrayListOf(1, 2)
    val edgelist4= arrayListOf(1, 3)
    val edgelist5= arrayListOf(3, 4)

    val edgelist = arrayListOf(edgelist1,edgelist2,edgelist3,edgelist4,edgelist5)


    println( convert_edgelist_adjacencylist(nvertices,edgelist)?.joinToString(",","[","]"))


}


fun countnumber_of_vertices(list: ArrayList<ArrayList<Int>>):Int{
val vertices = mutableSetOf<Int>()// add only unqiue elements
    for ((u,v) in list){
        vertices.add(u)
        vertices.add(v)
    }

return vertices.size
}

fun count_of_edgelist(list: ArrayList<ArrayList<Int>>):Int{
return list.size
}


fun convert_edgelist_adjacencylist(n:Int, edges:ArrayList<ArrayList<Int>>):ArrayList<ArrayList<Int>>?{

    val result = ArrayList<ArrayList<Int>>()
    for (i in 0..n){
        result.add(arrayListOf())
    }


    for(edge in edges)
    {
        result[edge[0]].add(edge[1])
        result[edge[1]].add(edge[0])
    }

    for(i in 0..result.size-1){
        if(result[i].size>1){
            result[i] = sortlist(result[i])
        }
    }

    return  result
}

fun sortlist(arr:ArrayList<Int>):ArrayList<Int>{
    var n = arr.size
    for(i in 0 until n ){
        var temp = arr[i]
        var j=i-1

        while(j>=0 && arr[j]>temp){
            arr[j+1] = arr[j]
            j--
        }
        arr[j+1] = temp
    }

    return arr

}