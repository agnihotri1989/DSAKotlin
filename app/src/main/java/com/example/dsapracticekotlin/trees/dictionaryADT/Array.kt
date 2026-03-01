package com.example.dsapracticekotlin.trees.dictionaryADT


fun main(){
    val dictionaryadt =""" In Dictionary Abstract Data type can be implement by  two 
        |contiguous Data structure and linked data structure 
        |contiguous DS store the key value pair of dictionary store in contiguous location in kotlin it means array with position and value  
        |and linked DS where the each key value pair of dictionary separated from each other in memory location and an individual 
        |key pair pointing to the next key value pair in collection
        |A simple example of Contiguous DS is Array and Simple example of Linked DS is Linked List
    """.trimMargin()

    val comparisontabel =""" 
 Operation          Unsorted Array                          SortedArray
 Search             O(n) (Linear Search)                    O(log n) (Binary Search)
 Insert             O(1) (At End) / O(n) (Specific Index)   O(n) (Find O(log n) (Binary Search) + Shift)
 Delete             O(n) (Find + Shift)                     O(n) (Find O(log n) (Binary Search) + Shift)""".trimMargin()

    //println(dictionaryadt)
    println(comparisontabel)

    val alist = arrayListOf("Alpha","Bravo","Charlie","Delta","Echo","Foxtrot")

    var target = "Zulu"

   // println("$target is present at ${unsortedarraysearch(alist,target)}")
    val targetinsert = "Bravo"
    val alistinsertion = arrayListOf("Alpha","Charlie","Delta","Echo","Foxtrot")
   // println("unsorted array insertion ${unsortedarrayinser(alistinsertion,targetinsert)}")
    val targetdelete = "Charlie"

    //println("unsorted array insertion ${unsortedarraydelete(alist,targetdelete)}")
    var targetsorted="Echo"
    val alistsorted = arrayListOf("Alpha","Bravo","Charlie","Delta","Echo","Foxtrot")
  //  println("$targetsorted is present at position ${sortedarraySearch(alistsorted,targetsorted)} ")

    val alistsortedinsert = arrayListOf("Alpha","Charlie","Delta","Echo","Foxtrot")
    val targetinsertion ="Bravo"
   // println("$targetinsertion  is alistsorted as follows ${insertedSortedarray(alistsortedinsert,targetinsertion)}")
    var deleteinsertion ="Foxtrot"
   // println("$targetinsertion  is alistsorted as follows ${deleteSorted(alistsortedinsert,deleteinsertion)}")
}

fun unsortedarraysearch(arrayList: ArrayList<String>,target:String):Int{
//TODO:Time complexity is O(n)
    for (i in arrayList.indices){
        if(arrayList[i]==target)
            return i
    }

    return -1

}

fun unsortedarrayinser(arrayList: ArrayList<String>,target:String):ArrayList<String>{
//TODO:Time complexity is O(1) because adding at the end of list
   arrayList.add(target)
    //TODO: Time complexity is O(n), because it searches for index first and right shifting the other elements
    arrayList.add(1,target)

return arrayList
}

fun unsortedarraydelete(arrayList: ArrayList<String>,target:String):ArrayList<String>{
    val index = arrayList.indexOf(target) // Find the element (O(n))
    if (index != -1) {
        arrayList.removeAt(index) // Remove element (O(n) due to shifting)
    }
    return arrayList
}


fun sortedarraySearch(arrayList: ArrayList<String>, target: String):Int{
    //TODO: the time complexity of searching in O(log n)
    var left =0
    var right = arrayList.size-1
    while (left<=right){
        val mid =left+ (right-left)/2
        when{
            arrayList[mid] == target  -> return mid
            arrayList[mid] < target  -> left = mid+1
            else -> right = mid-1
        }
    }
return -1
}

fun insertedSortedarray(arrayList: ArrayList<String>,value:String):ArrayList<String>{
    val index = arrayList.binarySearch(value)
    val insertposition = if(index<0) -index -1 else index
    arrayList.add(insertposition,value) // O(n) due to shifting elements
    return arrayList
}

fun deleteSorted(arr: ArrayList<String>, value: String):ArrayList<String> {
    val index = arr.binarySearch(value)
    if (index >= 0) {
        arr.removeAt(index) // O(n) due to shifting elements
    }
    return arr
}
