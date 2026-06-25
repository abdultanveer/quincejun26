import database.Student

fun main() {
    var numberOfBooks: Int? = null

    val enc1: (String) -> String = { input -> input.toUpperCase() }
    println(encodeMsg("abc", enc1))

print( encodeMsg("abdul"){ ip->ip.toUpperCase()})
    println(encodeMsg("abc", ::enc2))

}


fun enc2(input:String): String = input.reversed()

fun encodeMsg(msg: String,
              encode: (String) -> String): String {
    return encode(msg)
}


fun sum(a:Int, b:Int):Int{
    return a+b
}