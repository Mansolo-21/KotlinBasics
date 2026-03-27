fun main(){
    //when expression - checks a value or conditions and runs the matching code
//a program that asks the user for number then display the day of the week
    print("Enter a number to display the day of the week: ")
    var num=readLine()?.toIntOrNull()
    when(num) {
        1 -> println("Today is Monday")
        2 -> println("Today is Tuesday")
        3 -> println("Today is Wednesday")
        4 -> println("Today is Thursday")
        5 -> println("Today is Friday")
        6 -> println("Today is Saturday")
        7 -> println("Today is Sunday")
        else -> println("Invalid Day")
    }
//a program that asks the user for marks then prints grade
print("Enter Marks to print gradeL: ")
    var marks=readln().toIntOrNull()?:0
    when{
        marks in 90..100 ->println("GRADE:A")
        marks in 80..90 ->println("GRADE:B")
        marks in 70..80 ->println("GRADE:C")
        marks in 60..70 ->println("GRADE:D")
    }
}
