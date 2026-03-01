package com.example.dsapracticekotlin.recursion

fun main(){


//    println("Welcome to recursion")

    val collected_mooney =raisemoney_recursion(100,1)
   // println("money collected $collected_mooney")
    val amount =100000
    var level =1
   // println(raisemoney_fromsingledonor(amount,level))

    val numberfac = 5
   // println("factorial of $numberfac is ${factorialrecursion(5)}")

    val numberofpower = 2
    val power =10
    //println(powerofnumber_recursion(numberofpower,power))

    val sizeofset =5
   // println("subset of set $sizeofset are ${subset_recursion(sizeofset)}")
    //println("subset of set $sizeofset are ${countsubset_divideconquer(sizeofset)}")

    val fornfibonacci =2
  //  println(find_fibonacci(fornfibonacci))

    val n=5
    var k=2
 //   println(find_combinations(n,k))


  //  println(towerofhanoi(4).joinToString(",","[","]"))


  //  println(combination_Enumeration_BinaryString(3).joinToString(",","[","]"))

}


fun raisemoney_recursion(money:Int, person:Int):Int{

    if(money*person==100000){
     //   println("person involed ${person}")
        return money*person
    }



    return raisemoney_recursion(money, person*10)
}

fun raisemoney_fromsingledonor(amount:Int,level:Int):String{
    if(amount<=100)
        return " 100 of money can be collected from  single donor all we have to reach level upto $level "
val increaselevel = level+1
    return raisemoney_fromsingledonor(amount/10,increaselevel)
}

fun factorialrecursion(number:Int):Int{
    if(number==1)
        return 1

    return number*factorialrecursion(number-1)

}


fun powerofnumber_recursion(number:Int,power:Int):Int{

    if(power==1)
        return  number

    return number* powerofnumber_recursion(number,power-1)
}

fun subset_recursion(size:Int):Int{
    if(size==0)
        return 1

    return 2* subset_recursion(size-1)//TODO: this is gonna take O(n) time
  //  return subset_recursion(size-1)+subset_recursion(size-1)//TODO: this is gonna take more time it's O(2^n)
}

fun count_all_subsets(n: Int): Int {
    // Write your code here.

    if (n == 0)
        return 1;

    var subsetVal = count_all_subsets(n/2)
    subsetVal = subsetVal * subsetVal

    if (n % 2 != 0) {
        subsetVal *= 2
    }

    return subsetVal
}

fun countsubset_divideconquer(size: Int):Int{
    if(size==0)
        return 1
  var subsetvalue =   count_all_subsets(size/2)
    subsetvalue = subsetvalue*subsetvalue
if(size%2!=0){
    subsetvalue*=2
}
    return subsetvalue
}


fun find_fibonacci(n: Int): Int {
    // Write your code here.

    if(n==1 || n==2)
        return 1
    return find_fibonacci(n-1)+find_fibonacci(n-2)
}


/*fun find_combinations(n: Int, k: Int): ArrayList<ArrayList<Int>> {
    val result = ArrayList<ArrayList<Int>>()
    val current = ArrayList<Int>()


    combos_recursive(1, n, k, current, result)
    return result
}

fun combos_recursive(
    curNumber: Int, n: Int, k: Int,
    current: ArrayList<Int>,
    result: ArrayList<ArrayList<Int>>
) {
    if (k == current.size) {
        result.add(ArrayList(current))

        return
    }

    if (curNumber == n + 1)
        return

    current.add(curNumber)
    combos_recursive(curNumber + 1, n, k, current, result)
    current.removeAt(current.size - 1)
    combos_recursive(curNumber + 1, n, k, current, result)
}*/


fun find_combinations(n: Int, k: Int): ArrayList<ArrayList<Int>> {
    // Write your code here.
    val curr_list = ArrayList<Int>()
    val res_list = ArrayList<ArrayList<Int>>()
    recursive_combo(1, n, k, curr_list, res_list)
    return res_list
}

fun recursive_combo(curr_num:Int,n:Int, k:Int,curr_list:ArrayList<Int>,res_list:ArrayList<ArrayList<Int>>){

    if(curr_list.size==k){
        res_list.add(ArrayList(curr_list))
        return
    }




    if(curr_num>n+1)
        return


    curr_list.add(curr_num)
    recursive_combo(curr_num+1,n, k,curr_list,res_list)
    curr_list.removeAt(curr_list.size-1)
    recursive_combo(curr_num+1,n, k,curr_list,res_list)
}


fun towerofhanoi(n:Int):ArrayList<ArrayList<Int>>{
var result = ArrayList<ArrayList<Int>>()

    helper(n, result,1,3,2)
    return result


}

fun helper(n:Int,result:ArrayList<ArrayList<Int>>,src:Int,dst:Int, aux:Int){
   if(n==1)
  result.add(arrayListOf(src,dst))
else{
       helper(n-1, result, src,aux,dst)
       result.add(arrayListOf(src,dst))
       helper(n-1,result,aux,dst,src)
}

}


fun combination_Enumeration_BinaryString(n:Int):ArrayList<String>{

    var result = ArrayList<String>()

    result = combination_helper(n)
    return result

}


fun combination_helper(n:Int):ArrayList<String>{
    if(n==1)

        return arrayListOf("0","1")

    var prev = combination_helper(n-1)
    val result = arrayListOf<String>()
    for (sub in prev){
        result.add(sub+"0")
        result.add(sub+"1")
    }

    return result

}





