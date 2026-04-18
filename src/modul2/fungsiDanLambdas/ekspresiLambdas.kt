package modul2.fungsiDanLambdas

fun main(args: Array<String>) {
    println(myFunction("Rekayasa Perangkat Lunak"))
    //Lambda Function
    val mylambda :(String)->Unit = {s:String->print(s)}
    val v:String = "Jurusan Teknik Informatika"
    mylambda(v)
    //Inline Function
    myFun(v,mylambda) //passing lambda as a parameter of another function
}
fun myFunction(x: String): String {
    var c:String = "Hey!! Welcome To ---"
    return (c +x)
}
fun myFun(a:String, action:(String)->Unit) { //passing lambda
    print("\nHeyyy!!!")
    action(a)// call to lambda function
}
