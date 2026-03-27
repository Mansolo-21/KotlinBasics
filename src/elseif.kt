/*
else..if-tests another conder
    if (condition1){
    //block of code to be executed if condition  1 is true
    }else if (condition2){
    //block of code to be executed if condition 2 is true
    }else{
    //block of code to be executed if all conditons are false
 */
fun main(){
    println("Enter Marks to print grades: " )
    var marks=readln().toIntOrNull()?:0
    if(marks in 90..100) {
        println("Grade :A")
    }else if(marks>=80){
        println("Grade:B")
    }else if(marks>=70){
    println("Grade:C")
    }else if(marks>=60){
        println("Grade:D")
    }else{
    println("FAILURE")
    }






}