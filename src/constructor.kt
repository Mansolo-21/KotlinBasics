class Student(var name:String, var age:Int,var course:String){
    fun info(){
        println("Student name is $name and age is $age and does $course")
    }
}
fun main(){
    //create an object
    val student1=Student("Miko",12,"MIT")
        student1.info()
    //create an object
    val student2=Student("Mike",18,"IT")
    student2.info()
}