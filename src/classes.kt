//a class is a template of an object
//object  is an instance of a class
//class-has properties and methods
class Person{
    //properties
    var name:String=""
    var age:Int=0
    var gender: String=""

    fun displayInfo(){
        println("Name is $name and age is $age ,gender $gender")
    }
}
class Car{
    //properties
    var brand:String=""
    var year :Int=0
    var color: String=""

    fun displayInfo(){
        println("The Brand of this car is $brand made in the year $year that is $color in color")
    }
}

fun main(){
    //create an object
    val person1=Person()
    person1.name="Axel"
    person1.gender="Male"
    person1.age=18
    //call the displayinfo
    person1.displayInfo()
    //create another object
    val person2=Person()
    person2.name="Axe"
    person2.gender="Female"
    person2.age=12
    person2.displayInfo()

    //create another object
    val person3=Person()
    person3.name="Abel"
    person3.gender="Male"
    person3.age=32
    person3.displayInfo()
    //create a car class
    val car1=Car()
    car1.brand="Toyota"
    car1.color="Silver"
    car1.year =1887
    //call the displayinfo
    car1.displayInfo()
    //create another object
    val car2=Car()
    car2.brand="Benz"
    car2.color="Grey"
    car2.year=1999
    car2.displayInfo()

    //create another object
    val car3=Car()
    car3.brand="Nike"
    car3.color="Blue"
    car3.year =2025
    car3.displayInfo()
    //create a car class


}