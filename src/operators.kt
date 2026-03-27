fun main(){
    //arithmetic operations - + -* / %
    // operators are used to perform operations on variables
    //Addition(+)
    var x=10
    var y=5
    println("The sum of $x and $y is ${x+y}")
    //Minus(-)
    println("The difference of $x and $y is ${x-y}")
    //Multiplication(*)
    println("The product of $x and $y is ${x*y}")
    //Division(/)
    println("The division of $x and $y is ${x/y}")
    //Modulus(%)
    println("The remainder of $x and $y is ${x%y}")
    //increment-adds 1 to variable
    ++x//(x=x+1)
    println("$x")
    //decrement-minus 1
    --y
    println("$y")
    //assignment operators-to assign values to variables
    var a=30
    println("$a")
    //addition assignment operators +=
    a+=5//(x=x+5)
    println("The new a is $a")
//logical operator and &&,or //,not!
    //and && returns true if both statements are true
    var b=5
    println(b>3 && b<10)
    println(b<3 && b<10)
//or || -returns true if one statement is true
    println(b<3 || b<10)
    //not ! returns the reverse
    println(!(b<3))
    //comparison operators <,>,<=,>=,==,!=
    var c=30
    var d=50
    println("Is $c greater than $d? ${c>d}")
    println("Is $c less than $d? ${c<d}")
    println("Is $c equal to $d? ${c==d}")
    println("Is $c greater than or equal to $d? ${c>=d}")
    println("Is $c less than or equal to $d? ${c<=d}")
    println("Is $c not equal to $d? ${c!=d}")
    //null safety operators
    // ?.-safe call operators
    //?:elvis operator -provides a default value on its left is null
    //!! -not -null assertion-forces kotlin to treat something as non-null
}