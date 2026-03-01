fun main(){
    val ll = LinkedList()
    ll.insertAtTail(5)
    ll.insertAtTail(2)
    ll.insertAtTail(3)
    ll.insertAtTail(4)
    ll.insertAtTail(1)

     ll.deleteatHead()


     ll.deletetail()

   println(ll.display().joinToString(", ","{","}"))



   //println(ll.search(10))
    ll.delete(10)
   // println(ll.display().joinToString(", ","{","}"))


    val comparisontabel =""" 
 Operation          Unsorted LinkedList                     Sorted LinkedList
 Search             O(n) (At head) O(n)                     O(n) (traversing to find the elements)
 Insert             O(1) (At End) / O(n) (Specific Index)   O(n) (Find O(log n) (Binary Search) + Shift)
 Delete             O(n) (Find + Shift)                     O(n) (Find O(log n) (Binary Search) + Shift)""".trimMargin()


 //   println(comparisontabel)

}






data class Node(val data:Int, var next:Node?=null)

class LinkedList{
    var head:Node?=null
    private var tail: Node? = null
    fun insertAtTail(value: Int) {
        val newNode = Node(value)
        if (tail == null) { // If the list is emptyƒ
            head = newNode
            tail = newNode


        }
        else {
           tail!!.next = newNode
           tail = newNode
        }
    }
    //TODO: Time Complexity for Insertion at head or insert unsorted list is O(1)
    fun insertatHead(data: Int){
        val newNode = Node(data)
       newNode.next = head
      head = newNode
    }

    //TODO: Time Complexity for insertion at tail require traversing so traverse upto last element hence  is O(n)
    fun insert(data: Int){
        val newNode = Node(data)
        if(head==null || head!!.data>data){
            newNode.next = head
            head = newNode

        }else{
            var current = head
            while (current?.next!=null && current.next!!.data<data){
                current = current.next
            }
            newNode.next = current!!.next
            current.next = newNode

        }
    }

    //
    fun display():ArrayList<Int>{
 val arrayList = arrayListOf<Int>()
        var temp = head
        while (temp!=null){
            arrayList.add(temp.data)

            temp = temp.next
        }
        return arrayList
    }

    fun search(data: Int):Boolean{
        var temp = head
        while (temp!=null){
            if(temp.data==data)
            {
return true
            }
            temp = temp.next
        }
return false
    }
//TODO :Delete (by value) You have to search for the element first, which takes O(N), then delete it.
    fun delete(data: Int){

        if(head==null) return
        //TODO: deleting at head , so time complexity requires O(1) for deleting an element at head
        if(head?.data == data)
        {
            head = head!!.next
        }

        var current = head
        var prev:Node?=null
        //TODO: deleting at tail , you must traverse to find the previous node before deletion.
        while (current!=null && current.data!=data){
            prev = current
            current = current.next
        }
if(current==null) return
        prev?.next = current.next

    }
//TODO: delete head takes O(1) time as it is top of the linkedlist
    fun deleteatHead(){
if(head==null) return
        head = head?.next
    }

    fun deletetail(){
        var temp = head
        var prev:Node?=null
        while (temp?.next!=null){
            prev = temp
            temp = temp.next

        }
        prev?.next =null
        temp =prev
    }
}