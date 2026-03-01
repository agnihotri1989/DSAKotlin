package com.example.dsapracticekotlin.trees

import com.example.dsapracticekotlin.trees.bst.BinaryTreeNode
import kotlin.math.absoluteValue


fun main(){
//HashTable does not maintain order
    val ht= HashTable(5)
   /* ht.inserting_using_double_hashing("red")
    ht.inserting_using_double_hashing("orange")
    ht.inserting_using_double_hashing("blue")*/
    val alist = arrayListOf(44,17,88,8,32,65,97,28,54,82,93,29,76,80)
   for(item in alist){
       ht.insert(item.toString())
   }


  // println(ht.hash("orange"))
  //ht.display()
 // println( ht.displaylist())


    //TODO: check if a key present in hashtable or not
   // println(ht.search("Blue".lowercase()))
   // ht.delete("orange")
    println( ht.displaylist())

    println("Maximum element in hashtable: ${ht.findmax()}")
    println("Minimum element in hashtable: ${ht.finmin()}")

}


data class Node(val key:String, var next:Node?=null)

class HashTable(private val size:Int){
    private val table = Array<Node?>(size) { null }



     fun hash(key:String):Int{

        return (key.hashCode().absoluteValue)%size

    }

    fun hash1(key:String):Int{
        return (key.hashCode().absoluteValue)%size
    }

    fun hash2(key: String):Int{

        return getPrimenumber(size)-(key.hashCode().absoluteValue % getPrimenumber(size))
    }

    fun getPrimenumber(size: Int):Int{
        val list = arrayListOf<Int>()
        for (num in 0..size) {
            if (isPrime(num))
                list.add(num)

        }
        var index =1
        if(list[list.size-index]==size)
            index+=1
        return list[list.size-index]
    }

    fun isPrime(num:Int):Boolean{
        if(num<=1) return false
        if(num==2) return true
        if(num==3) return true
        if (num % 2 == 0 || num % 3 == 0) return false

        var i=5
            while (i*i<=num){
                if(num%i==0 || num%(i+2)==0) return false
                i+=6
            }
        return true
    }

    fun insert(key: String){
    val index = hash(key)
        var current = table[index]
        if(current==null)
        {
            table[index] = Node(key)
            return
        }

        // Collision handling using chaining (linked list)
        while (current!!.next != null) {
            if (current.key == key) return // Avoid duplicates
            current = current.next
        }
        current.next = Node(key)
    }

    fun inserting_using_linear_probing(key:String){
        var index = hash(key)

        while (table[index]!=null){
            index = (index+1)%size
        }
        table[index] = Node(key)
    }

    fun inserting_using_quad_probing(key:String){
        var index = hash(key)
        var i=1
        while(table[index]!=null){
            index = (index+i*i)%size
            i++
        }
        table[index] = Node(key)
    }

    fun inserting_using_double_hashing(key:String){
        var index = hash1(key)
        var i=1
        while (table[index]!=null){
            index = (hash1(key)+i*hash2(key))%size
            i++

        }
        table[index] = Node(key)
    }

    //TODO: Time complexity is O(1) as we only need to find the element by indexing and set it to true
    fun search(key:String):Boolean{
        var index = hash1(key)
        var i=1
        while (table[index]!=null){

            if(table[index]?.key==key)
                return true
            index = (hash1(key)+i*hash2(key))%size
            i++

        }
return false


    }


    //TODO: Time complexity is O(1) as we only need to find the element by indexing and set it to null
    fun delete(key: String):Boolean{
        var index = hash1(key)
        var i=1
        while (table[index]!=null){

            if(table[index]?.key==key){
                table[index]= null
                return true
            }


            index = (hash1(key)+i*hash2(key))%size
            i++

        }
        return false
    }

    // Display function
    fun display() {
        for (i in table.indices) {
            print("Index $i: ")
            var current = table[i]
            while (current != null) {
                print("${current.key} -> ")
                current = current.next
            }
            println("null")
        }
    }

    fun displaylist():List<String>{
        var list = arrayListOf<String>()
        for (item in table){
            var current = item
            while (current!=null){
                current.key.let {     list.add(current!!.key) }

                current =current.next
            }
        }
        return list
    }

    fun findmax():Int?{
        var max:Int?=null
        for (node in displaylist()){
            val num = node.toIntOrNull() ?: continue
            if(max==null || num>max){
                max =num
            }
        }
        return max
    }
    fun finmin():Int?{
        var min:Int?=null
        for (node in displaylist()){
            val num = node.toIntOrNull() ?: continue
            if(min==null || num<min){
                min =num
            }
        }
        return min
    }
}