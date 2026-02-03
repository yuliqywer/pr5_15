fun main(){
    try{
        var x:Int
        println("Введите трехзначное число: ")
        x = readln()!!.toInt()
        if (x>=100&&x<=999){
            var tr:Int
            tr = x%10
            var vt:Int
            vt = x/10%10
            var pr:Int
            pr = x/100
            var a:Int
            println("Введите число A: ")
            a = readln()!!.toInt()
            var rez = pr*vt*tr
            if(rez%a == 0){
                println("Произведение цифр $x кратно $a")
            }
            else{
                println("Произведение цифр $x не кратно $a")
            }
        }
    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}