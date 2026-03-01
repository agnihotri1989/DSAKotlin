package com.example.dsapracticekotlin.trees.bst

import java.util.*

class TreeNode(var value: Int) {
    var left: TreeNode? = null
    var right: TreeNode? = null
}

class BinaryTree {
    var root: TreeNode? = null

    // Function to insert a new node in level-order
    fun insert(value: Int) {
        val newNode = TreeNode(value)
        if (root == null) {
            root = newNode
            return
        }

        val queue: Queue<TreeNode> = LinkedList()
        queue.add(root)

        while (queue.isNotEmpty()) {
            val node = queue.poll()

            // Insert at the first empty position
            if (node.left == null) {
                node.left = newNode
                return
            } else {
                queue.add(node.left)
            }

            if (node.right == null) {
                node.right = newNode
                return
            } else {
                queue.add(node.right)
            }
        }
    }

    // Preorder traversal (Root -> Left -> Right)
    fun preOrderTraversal(node: TreeNode?) {
        if (node != null) {
            print("${node.value} ")
            preOrderTraversal(node.left)
            preOrderTraversal(node.right)
        }
    }

    // Iterative Preorder Traversal using Stack
    fun preOrderTraversalIterative(root: TreeNode?) {
        if (root == null) return

        val stack = Stack<TreeNode>()
        stack.push(root)

        while (stack.isNotEmpty()) {
            val node = stack.pop()
            print("${node.value} ")

            // Push right child first so that left child is processed first
            node.right?.let { stack.push(it) }
            node.left?.let { stack.push(it) }
        }
    }
}

fun main() {
    val binaryTree = BinaryTree()
    val values = listOf(1, 2, 3, 4, 5, 6, 7)

    for (value in values) {
        binaryTree.insert(value)
    }

    println("Preorder Traversal:")
    binaryTree.preOrderTraversal(binaryTree.root)  // Output: 1 2 4 5 3 6 7
}