fun main(){
    try{
        var a:Int
        println("Введите число от 0 до 9: ")
        a = readln()!!.toInt()
        if (a >= 0 && a <= 9){
            when(a){
                0 -> println("Ноль")
                1 -> println("Один")
                2 -> println("Два")
                3 -> println("Три")
                4 -> println("Четыре")
                5 ->println("Пять")
                6 ->println("Шесть")
                7 ->println("Семь")
                8 ->println("Восемь")
                9 ->println("Девять")
            }

        }
        else {
            println("Число должно быть от 0 до 9")
        }
    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}