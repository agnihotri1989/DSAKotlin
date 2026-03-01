package com.example.dsapracticekotlin

import java.util.*


class Graph(private val vertices: Int) {
    private val adjList: Array<MutableList<Int>> = Array(vertices) { mutableListOf() }

    // Add edge to the graph
    fun addEdge(v: Int, w: Int) {
        adjList[v].add(w)
    }

    // BFS algorithm starting from a given vertex
    fun bfs(startVertex: Int): List<Int> {
        // Track visited vertices
        val visited = BooleanArray(vertices) { false }
        // Store the BFS traversal result
        val result = mutableListOf<Int>()
        // Queue for BFS
        val queue = ArrayDeque<Int>()

        // Mark the starting vertex as visited and enqueue it
        visited[startVertex] = true
        queue.add(startVertex)

        while (queue.isNotEmpty()) {
            // Dequeue a vertex and add to result
            val vertex = queue.removeFirst()
            result.add(vertex)

            // Visit all adjacent vertices
            for (neighbor in adjList[vertex]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true
                    queue.add(neighbor)
                }
            }
        }

        return result
    }
}

fun main() {
    // Create a graph with 6 vertices
    val graph = Graph(6)

    // Add edges
    graph.addEdge(0, 1)
    graph.addEdge(0, 2)
    graph.addEdge(1, 3)
    graph.addEdge(2, 3)
    graph.addEdge(2, 4)
    graph.addEdge(3, 4)
    graph.addEdge(3, 5)

    // Perform BFS starting from vertex 0
    val bfsResult = graph.bfs(0)
    println("BFS traversal starting from vertex 0: ${bfsResult.joinToString(" -> ")}")
}










