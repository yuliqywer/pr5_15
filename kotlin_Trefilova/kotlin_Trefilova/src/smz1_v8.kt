fun main(){
    try{
        var x:Double
        println("Введите х: ")
        x = readLine()!!.toDouble()
        var a:Double
        a = -3 * x + 9
        var b:Double
        b = (x*x*x)/((x*x) + 8)
        when(x){
            in 4.0..100000000.0 -> println("F(x) = $a")
            in -10000000000.0..3.0 -> println("F(x) = $b")
        }
    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}