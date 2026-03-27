//function is a block of code that does a specific task
fun main(){
    println("Hello from main function")
    //calling the function
    firefox()
    greetings("Johari",18)

    //store the return value in a variable

    var result=addtwonumbers(65,33)
    println(result)
    //print the returned value
    println(addtwonumbers(82,28))
    println(multiplytwonumber(45,35))
    println(areaofrectangle(12,3))
    println(areaofcircle(7))
}
//another function
fun firefox(){
    println("Hello this a Kotlin function")
}
//function with parameters
fun greetings(name:String,age:Int=18){
println("Hi $name ,you are $age years old  ")
}
//function with return keyword
fun addtwonumbers(x: Int,y: Int):Int{
    return x+y
}
//function that multiplies two numbers
//short hand method
fun multiplytwonumber(a: Int,b: Int)=a*b
/*

fun multiplytwonumber(a: Int,b: Int) {
    return a*b
}
*/
//function that calculates area of a rectangle
fun areaofrectangle(l:Int,w:Int)=l*w

//function that calculates area of a circle
fun areaofcircle(r: Int,q: Int=22/7)=q*r*r