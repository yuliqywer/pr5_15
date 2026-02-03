fun main(){
    try {
        var a:Double
        println("Введите первое число:")
        a = readln()!!.toDouble()
        var b:Double
        println("Введите второе число:")
        b = readln()!!.toDouble()
        if (a>b){
            a = a+1
            println("a = $a , b = $b")
        }
        else if (b>a){
            b = b +1
            println("a = $a , b = $b")
        }
        else {
            a = a*a*a
            println(a)
        }
    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}