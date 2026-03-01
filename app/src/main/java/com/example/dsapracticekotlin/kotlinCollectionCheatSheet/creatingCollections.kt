package com.example.dsapracticekotlin.kotlinCollectionCheatSheet

import com.example.dsapracticekotlin.trees.linkedhashseetOf

fun main(){

    println("this is simple array-> ${simpleArray().joinToString(",","[","]")}")
    println("this is simple array with primitive-> ${simpleArraywithPrimitive().joinToString(",","[","]")}")
    println("this is simple array copy of -> ${copyopfArrays().joinToString(",","[","]")}")
    println("this is simple array partial copy of -> ${partialcopyopfArrays().joinToString(",","[","]")}")
    println("this is simple list -> ${simplelistof().joinToString(",","[","]")}")
    println("this is empty list -> ${emptylistof().joinToString(",","[","]")}")
    println("this is  no null list or ignoring null -> ${listwithnonullelements().joinToString(",","[","]")}")
    println("this is  simple set(do duplicate allowed) -> ${simpleset().joinToString(",","[","]")}")
    println("this is  emptyset -> ${emptysetof().joinToString(",","[","]")}")
    println("this is  simple map -> ${simplehashmap()}")
    println("this is  empty map -> ${simpleemptymap()}")
    println("this is  mutablelistof -> ${simplemutablelist()}")
    println("this is  mutablesetof -> ${simplemutableSetof()}")
    println("this is  mutablemapof -> ${simplemutablemapof()}")


}

fun simpleArray():Array<Int>{
    return arrayOf(1,2,3)

}

fun simpleArraywithPrimitive():IntArray{
    return intArrayOf(10,20,30,40)
    //or
   // return doubleArrayOf(10.0,20.0)
    //or
   // return longArrayOf(10.0,20.0)
    //or
   // return flotArrayOf(10.0,20.0)

}

fun copyopfArrays():Array<Int>{
    return simpleArray().copyOf()

}
fun partialcopyopfArrays():Array<Int>{
    return simpleArray().copyOfRange(0,2)

}
fun simplelistof():List<Int>{
    return listOf(1,2,3)
    //or
   // return arrayListOf(1,2,3)

}
fun emptylistof():List<Int>{
    return emptyList()
    //or
   // return listOf()
}
fun listwithnonullelements():List<Int>{
    return listOfNotNull(1,null,3,4,5,null,7,8)
}

fun simpleset():Set<Int>{
    return setOf(1,2,1,3,4)
    //or
    //return hashSetOf(1,1,2,3)
    //or
 //return linkedSetOf(1,2,2,2,2,3,4)
}

fun emptysetof():Set<Int>{
    return emptySet()
    //or
   // return setOf()
    //or
    //return hashSetOf()
    //or
    //return linkedSetOf()
}

fun simplehashmap():Map<String,Int>{
    return mapOf(Pair("hi",1),Pair("hello", 2))
    //or
    //return mapOf("hi" to 1, "hello" to 2)
}

fun simpleemptymap():Map<String,Int>{
    return emptyMap()
    //or
    //return mapOf("hi" to 1, "hello" to 2)
}

fun simplemutablelist():MutableList<Int>{
    return mutableListOf(1,2,3,4)

}
fun simplemutableSetof():MutableSet<Int>{
    return mutableSetOf(1,2,3,3,4,5)
}

fun simplemutablemapof():MutableMap<Int,Int>{
    return mutableMapOf(1 to 1, 2 to 2)
}
