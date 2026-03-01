package com.example.dsapracticekotlin.kotlinCollectionCheatSheet

import java.io.Serializable

fun main(){
    println("welcome collections operators")
    println("this is plus operator add 1 to existing simple list -> ${plusmethod().joinToString(",","[","]")}")
    println("this is plus operator to list iterable to existing simple list -> ${plusiterablemethod().joinToString(",","[","]")}")
    println("this is minus operator to minus elements  to existing simple list -> ${minusmethod().joinToString(",","[","]")}")
    println("this is minus operator to minus list iterable elements to existing simple list  -> ${minusiterablemethod().joinToString(",","[","]")}")
    println("this is plus operator add pair to existing simple map -> ${plusmethodMap()}")
    println("this is plus operator to add map object to existing map -> ${plusmapemethod()}")
    println("this is minus operator to minus list iterable elements to existing simple list  -> ${minusmethodMap()}")
    println("this is minus operator to minus list iterable elements to existing simple list  -> ${minusmapmethod()}")
    println("this is plus operator to add element in mutablelist  -> ${mutablelistadd().joinToString(",","[","]")}")
    println("this is minus operator to add element in mutablelist  -> ${mutablelistminus().joinToString(",","[","]")}")
    println("this is minus operator to add element in mutablemap  -> ${minusmutablemapmethod()}")
    println("this is plus operator to add element in mutablemap  -> ${plusmutablemapemethod()}")
}
//TODO: for iterables
fun plusmethod(): List<Int> {
    return simplelistof() + 1
}
fun plusiterablemethod(): List<Int> {
    return simplelistof() + listOf(5,6,8)
}

fun minusmethod(): List<Int> {
    return simplelistof() - 1
}
fun minusiterablemethod(): List<Int> {
    return simplelistof()  - listOf(1,3)
}

//TODO: for Maps


fun plusmethodMap(): Map<Int,Int> {
    val mapint = mapOf(1 to 1, 2 to 2)
    return mapint + Pair(3,3)
}
fun plusmapemethod(): Map<Int,Int> {
    val mapint = mapOf(1 to 1, 2 to 2)
    return mapint+ mapOf(3 to 3,4 to 4)
}

fun minusmethodMap(): Map<Int, Int> {
    val mapint = mapOf(1 to 1, 2 to 2)
    return mapint - 2
}
fun minusmapmethod(): Map<Int, Int> {
    val mapint = mapOf(1 to 1, 2 to 2,Pair(3,3),4 to 4)
    return mapint  - listOf(3,4)
}

fun mutablelistadd():MutableList<Int>{
    val mList = mutableListOf(1,2,3)
    mList +=1
    return mList
}
fun mutablelistminus():MutableList<Int>{
    val mList = mutableListOf(1,2,3)
    mList -=1
    return mList
}

fun minusmutablemapmethod(): MutableMap<Int, Int> {
    var mapint = mutableMapOf(1 to 1, 2 to 2,Pair(3,3),4 to 4)
    mapint -=1
    return mapint
}

fun plusmutablemapemethod(): MutableMap<Int,Int> {
    val mapint = mutableMapOf(1 to 1, 2 to 2)
    mapint+= mutableMapOf(3 to 3)
    return mapint
}