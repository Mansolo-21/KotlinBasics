data class User(val name:String,val email:String){
    fun info(){
    println("Username is $name email is $email")
    }
}
fun main(){
    //create an object
    val user1=User("Johari","solomonjohari@gmail.com")
    println(user1)
    user1.info()
    //copy()
    val user2=user1.copy("Jane","jane@gmail.com")
    println(user2)
    user2.info()
}