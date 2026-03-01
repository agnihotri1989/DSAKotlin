package com.example.dsapracticekotlin.trees

import java.util.LinkedHashSet


fun main(){
dictironary()
}


//TODO: In kotlin we define dictionary as Map to store key value pairs
fun dictironary(){

  //immutableMap()
   //mutableMap()

    //TODO: Set
    //immutableSetof()
    //mutableSetoof()
   // hashsetof()
   // linkedhashseetOf()
   // sortedSet()
    setoperations()
}

fun immutableMap(){
    val immutablemap = mapOf(
        "A for" to "Apple",
        "B for"  to "Ball",
        "C for" to "Cat"
    )



    for( (key,value) in immutablemap){
        println("$key  $value")
    }


}

fun mutableMap(){
    val mutableMap = mutableMapOf(
        "A for" to "Apple",
        "B for"  to "Ball",
        "C for" to "Cat"
    )


    for( (key,value) in mutableMap){
        println("$key  $value")
    }



}

fun Setinkotlin(){

}

fun immutableSetof(){
    val numbers = setOf(1,2,3,4,5,6)

    println(numbers)
}

fun mutableSetoof(){
    val numbers = mutableSetOf(1,2,3,4,5,6)
    println(numbers)
    numbers.add(7)
    numbers.remove(2)
    println(numbers)
}

//TODO:A HashSet is an implementation of MutableSet that uses a hash table.
fun hashsetof(){
    val hashSet = hashSetOf("apple", "banana", "cherry")
    hashSet.add("date")
    println(hashSet)
}

fun linkedhashseetOf(){
    val linkedset = linkedSetOf("apple", "banana", "cherry")
linkedset.add("date")
    println(linkedset)
}

fun sortedSet(){
    val sortedsetof = sortedSetOf("date","banana","apple")
    sortedsetof.add("cherry")
    println(sortedsetof)
}

fun setoperations(){
    val set1 = setOf(1, 2, 3, 5)
    val set2 = setOf(3, 4,2, 5)
println("combine element for Set is union ${set1 union set2}")
    println("common elements for Set in intersect ${set1 intersect set2}")
        println("elements in Set1 but not is Set2 is substract ${set1 subtract  set2}")

}
