package com.example.dsapracticekotlin.kotlinCollectionCheatSheet

fun main(){
    println("Welcome to aggregators")
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives accumulated value and current value like 10+1+2+3+4
        |${foldlist()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives index as first value like 10+1+2
        |${foldindexed()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from right  to left.
        |Lambda receives index as first value like 10+4+3+2+1
        |${foldRight()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives index as first value like 10+1+2
        |${foldRightindexed()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives index as first value like 10+1+2
        |${reduce()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives index as first value like 10+1+2
        |${reduceright()}
    """.trimMargin())
    println("""Accumulates value starting with initial and applying operation from left to right.
        |Lambda receives index as first value like 10+1+2
        |${reducerightIndexed()}
    """.trimMargin())
}

fun foldlist():Int{
    return listOf(1,2,3,4).fold(10){ accumulator,value->
        accumulator+value

    }
}

fun foldindexed():Int{
    return listOf(1,2,3,4).foldIndexed(10){idx, accumulator,value->
        if(idx==2) accumulator else
        accumulator+value

    }
}

fun foldRight():Int{
    return listOf(1,2,3,4).foldRight(10){value, accumulator->

            accumulator+value

    }
}

fun foldRightindexed():Int{
    return listOf(1,2,3,4).foldRightIndexed(10){idx, value,accumulator->
        if(idx==2) accumulator else
            accumulator+value

    }
}

fun reduce():Int{
    return listOf(1,2,3,4).reduce  { accumulator,value->
        accumulator+value

    }
}
fun reduceright():Int{
    return listOf(1,2,3,4).reduceRight  { value,accumulator->
        accumulator+value

    }
}

fun reducerightIndexed():Int{
    return listOf(1,2,3,4).reduceRightIndexed { idx, value, accumulator ->
        if(idx==2) accumulator else accumulator+value
    }
}