package com.example.dsapracticekotlin.trees.bst

fun main(){
    println("Welcome to Binary Search Tree")

 // val bst:BinaryTreeNode? =  build_a_bst(arrayListOf(44,17,88,8,32,65,97,28,54,82,93,29,76,68,80))
  val bst:BinaryTreeNode? =  build_a_bst(arrayListOf(-10,-3,0,5,9))



    /*print("max is ")
    println(get_maximum_value(bst))
    print("min is ")
    println(get_minimum_value(bst))*/

//   println(findthesuccessor(bst,88))
   // println(findthepredesessor(bst,54))

//    deleteBST(bst,68)
    inOrderTraversal(bst)
    println("---------------")
 // var newbst = deleteBST(bst, arrayListOf(5, 6, 7, 10))
/*var newbst = deleteNode(bst,10)
    inOrderTraversal(newbst)*/

}


fun inOrderTraversal(root:BinaryTreeNode?){
   if(root==null) return
    print("${root.value}, ")
    inOrderTraversal(root.left)

    inOrderTraversal(root.right)

}




//For your reference:
class BinaryTreeNode(value: Int) {
    var value: Int
    var left: BinaryTreeNode?
    var right: BinaryTreeNode?

    init {
        this.value = value
        left = null
        right = null
    }
}
fun build_a_bst(values: ArrayList<Int>): BinaryTreeNode? {
    // Write your code here.
    var root :BinaryTreeNode?=null
    for(value in values){
        val node = insertBST(root,value)
        if(root == null){
            root = node
        }
    }

    return root
}

fun get_maximum_value(root: BinaryTreeNode?): Int {
    // Write your code here.
    if(root==null) return 0
 var current = root
    while (current?.right!=null){
        current = current.right
    }


    return current!!.value
}



//TODO: The function should return the smallest number in the right subtree of the node if key is gresater than the node value
fun findthesuccessor(root: BinaryTreeNode?, key: Int): Int {
    if (root == null) return 0


    var current = root
    var successor: BinaryTreeNode? = null
    while (current != null) {
        if (key < current.value) {
            successor = current  // Potential successor
            current = current.left
        } else if (key > current.value) {
            current = current.right
        } else {
            // Found the node, now find its successor
            return current.right?.let { get_minimum_value(it) } ?: (successor?.value ?: 0)
        }
    }
    return 0
}

//TODO: The function should return the larget number in the left subtree of the node if key is lower than the node value
fun findthepredesessor(root: BinaryTreeNode?,key:Int):Int{
    var current = root
    var predecessor: BinaryTreeNode? = null

    while (current != null) {
        if (key > current.value) {
            predecessor = current  // Potential predecessor
            current = current.right
        } else if (key < current.value) {
            current = current.left
        } else {
            // Found the node, now find its predecessor
            return current.left?.let { get_maximum_value(it) } ?: (predecessor?.value ?: 0)
        }
    }
    return 0
}
fun get_minimum_value(root: BinaryTreeNode?):Int {
    // Write your code here.
    if(root==null) return 0
    var current = root
    while (current?.left!=null){
        current = current.left
    }


    return current!!.value
}
fun insertBST(root:BinaryTreeNode?,value:Int):BinaryTreeNode{
    val newNode = BinaryTreeNode(value)
    if(root==null) return newNode

    var prevnode :BinaryTreeNode?=null
    var currentnode = root
    while(currentnode!=null){
        if(value<currentnode.value){
            prevnode= currentnode
            currentnode = currentnode.left
        }else
        {
            prevnode= currentnode
            currentnode = currentnode.right
        }




    }
    if(value< prevnode?.value!!)
        prevnode.left = newNode
    else
        prevnode.right = newNode
    return root


}
fun deleteBST(root: BinaryTreeNode?, values: ArrayList<Int>): BinaryTreeNode? {
    var rootNode = root // Maintain a mutable root reference

    for (value in values) {
        rootNode = deleteNode(rootNode, value)
    }

    return rootNode
}

fun deleteNode(root: BinaryTreeNode?, value: Int): BinaryTreeNode? {
    if (root == null) return null


        var curr: BinaryTreeNode? = root
        var prev: BinaryTreeNode? = null

        // Step 1: Find the node to delete
        while (curr != null && curr.value != value) {
            prev = curr
            curr = if (value < curr.value) curr.left else curr.right
        }

        if (curr == null) return root // Node not found, return unchanged tree

        // Step 2: If node has two children
        if (curr.left != null && curr.right != null) {
            var successor: BinaryTreeNode? = curr.right
            var successorParent: BinaryTreeNode? = curr

            while (successor?.left != null) {
                successorParent = successor
                successor = successor.left
            }

            // Copy the successor's value to current node
            curr.value = successor!!.value

            // Delete the successor node
            if (successorParent!!.left == successor) {
                successorParent.left = successor.right
            } else {
                successorParent.right = successor.right
            }
        }
        // Step 3: If node has at most one child
        else {
            val child: BinaryTreeNode? = curr.left ?: curr.right

            if (prev == null) {
                return child // If deleting root node, return new root
            }

            if (prev.left == curr) {
                prev.left = child
            } else {
                prev.right = child
            }
        }



    return root
}

/*fun deleteBST(root:BinaryTreeNode?,value:Int):BinaryTreeNode?{

    var curr = root
    var prev:BinaryTreeNode? = null
    while (curr!=null){
        if(value== curr.value)
            break
        else if(value<curr.value){
            prev = curr
            curr = curr.left
        }
        else{
            prev = curr
            curr = curr.right
        }
    }

    //TODO: this is case if want to delete a node from a tree which has both child means neither of null , then we will givie priority to successor of the key to be deleted


    if(curr?.left!=null && curr.right!=null){
        var successor:BinaryTreeNode? = curr.right
        var prev = curr

        while (successor?.left!=null){
            prev = successor
            successor = successor.left

        }
        curr.value = successor?.value!!
        if(successor== prev?.left)
            prev.left = successor.right
        else
            prev?.right = successor.right


    }

//TODO: this is case if want to delete a  node from tree which has only a child means a node which either left is null or right is null
    var child:BinaryTreeNode? = null
    if(curr?.left==null && curr?.right!=null)
        child = curr.right
    if(curr?.left!=null && curr.right==null)
        child = curr.left

    if(child!=null){
        if(prev==null){

            return child

        }
        if(curr==prev?.left)
            prev.left=child
        else
            prev.right = child
    }

    //TODO: this is case  if want to delete a leaf node from tree means a node which doesn't have right and left subtree both are null
if(prev==null)
    return null
    if(curr?.left==null && curr?.right==null){
        if(curr?.value == prev?.left?.value)
            prev?.left= null
        else if (curr?.value == prev?.right?.value)
            prev?.right =null
    }


    return root

}*/
