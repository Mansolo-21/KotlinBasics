fun main(){
    /*
    for loop-used to iterate thru a collection :array,list
     */
    val students=listOf("James","Mwangi","Luke")
println(students)
    //loop through a list
    for(x in students){
        println(x)
    }
    //looping thru an array
    var fruits=arrayOf("apple","bananas","Mangoes")
    for (fruit in fruits){
        println(fruit)
    }
    //looping through a range
    //2..8
    for (y in 2..8){
        println(y)
    }
    for(z in 'e'..'j')
        println(z)
}