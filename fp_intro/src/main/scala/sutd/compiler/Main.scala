package sutd.compiler.helloworld

object Main {
    def main(args:Array[String]):Unit =
        println("hello world")

    def plus_one(x:Int):Int = x + 1

    


    ///def findMax(l:List[Int]):Int = l match {
    ///    case Nil => Int.MinValue
    ///    case (h::t) => 
    ///        val maxt = findMax(t)
    ///        if (h > maxt) h else maxt
    }
    ///println(findMax(List(3,1002,3,4,5)))
///}