package com.example.dsapracticekotlin.kotlinCollectionCheatSheet


fun main(){
   /* println("welcome to transformers")
    println("return maps containing key value pair created by lambda\n ${associate()}")
    println("returns a new list by transforming all elements from intitial iterable \n ${map()}")
    println("returns a list that contains only element not null \n ${mapnonull()}")
    println("returns a new list by transforming all elements from the initial iterable.Lambda recieves index as first value and element at second\n ${mapindexed()}")
    println("combination of map, mapindexed, mapindexednotnull\n ${mapindexednotnull()}")
    println("transform all elements from a map, recieves a pair to lambda, lambda returns value is the new key of original value\n ${mapKeys()}")
    println("transform all elements from a map, recieves a pair to lambda, lambda returns value is the new value of original key\n ${mapValue()}")
    println("reverse a list \n ${reverselist()}")
    println("split collection into to based on prediciate \n ${partition().first} and ${partition().second}")
    println("Takes a range from collection based on indexes and from greater than or equal to start index to less than or equal to end index \n ${sliceanarray()}")
    println("simple function to sort the list\n ${sortedlist()}")
    println("simple function to sort the list by descending\n ${sortbydescending()}")
    println("Takes in a comparator and uses that to sort elements in iterable, kotlin uses merge sort algorithm \n ${sortWith()}")
    println("Takes element of all passed in collections and returns a collection with all those elements \n ${flatten()}")*/
    println("Transform elements and flatten them after transformation \n ${flatmapwithtransform()}")
   /* println("Create a list of pair from two iterables as many pairs as values in shorter of the original iterables \n ${ziplist()}")
    println("Create a list of pair from two iterables as many pairs as values in shorter of the original iterables.Lambda receives both items on that index from iterables \n ${zipwithpredicate()}")
    println("Reverse the operation from zip. Takes in an iterable of Pairs and returns them as Pair of List \n ${unzip()}")*/
}

//return maps containing key value pair created by lambda
fun associate():Map<String,Int>{
    val mList = listOf(1,2,3)
   return mList.associate {
        Pair(it.toString(),it)
    }

}

//returns a new list by transforming all elements from intitial iterable
fun map():List<Int>{
    val mList = listOf(1,2,3)
    return mList.map { it+1 }
}

//returns a list that contains only element not null
fun mapnonull():List<Int>{
    val numbers = listOf("1", "2", "three", "4", "five", null, "6")
    return  numbers.mapNotNull { it?.toIntOrNull() }
}


fun mapindexed():List<Int>{
    val mList = listOf(1,2,3)
  return  mList.mapIndexed { index, value ->
        if(index ==0) value+1 else value*10
    }
}

fun mapindexednotnull():List<Int>{
    val mList = listOf(1,2,3)
    return  mList.mapIndexedNotNull { index, value ->
        if(index ==0) null else value*10
    }
}

fun mapKeys():Map<String,Int>{
    val mMap = mapOf("hi" to 1, "hello" to 2)
    return  mMap.mapKeys { pair-> pair.key+" kshitiz"
    }
}

fun mapValue():Map<String,Int>{
    val mMap = mapOf("hi" to 1, "hello" to 2)
    return mMap.mapValues { entry->entry.value*10 }
}

fun reverselist():List<Int>{
    return listOf(1,2,3,4).reversed()
}

fun partition():Pair<List<Int>,List<Int>>{
    return listOf(1,2,3,4).partition { it<3 }
}

fun sliceanarray():List<Int>{



    return listOf(1,2,3,4,5,6,7,8,9).slice(2..4)
}

fun sortedlist():List<Int>{
    return listOf(98,100,49,28,51,68).sorted()
}


fun sortbydescending():List<Int>{
    return listOf(98,100,49,28,51,68).sortedByDescending { it }
}

fun sortWith(): List<Int> {
    return listOf(1, 2, 3).sortedWith({ x, y ->

        when {
            x == 2 -> 1
            y == 2 -> -1
            else -> y - x
        }
    })
}

fun flatten():List<Int>{
    val mList= listOf(3,2,1)
    val mSet  = setOf(4,5,6)
    return listOf(mList,mSet).flatten()
}

fun flatmapwithtransform():List<Int>{
    val mList= listOf(3,2,1)
    val mSet  = setOf(4,5,6)
    //return listOf(mList,mSet).flatMap { iterable:Iterable<Int>-> iterable.map { it*10 }}
    //or

    return listOf(mList, mSet).flatMap { it.map { num -> num * 2 } }
 //   return listOf(mList, mSet).map { it+1 }
}

fun ziplist():List<Pair<Int,Int>>{
    val mList= listOf(3,2,1)
    return listOf(1,4).zip(mList)
}
fun zipwithpredicate():List<Pair<Int,Int>>{
    val mList= listOf(3,2,1)
    return listOf(1,4).zip(mList){
        firstelem, secondelem->
        Pair(firstelem-2,secondelem+2)
    }
    }

    fun unzip():Pair<List<Int>,List<Int>>{

        return listOf(Pair(1,1),Pair(2,2)).unzip()

    }
