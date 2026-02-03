fun main(){
    try{
        var a:Int
        println("Введите возраст в годах: ")
        a = readln()!!.toInt()
        if(a>=0 && a<=100) {
            when (a) {
                in 0..2 -> println("младенец")
                in 3..7 -> println("Дошкольный возраст")
                in 8..12 -> println("Младший школьный возраст")
                in 13..15 -> println("Подростой")
                in 16..22 -> println("Юность")
                in 23..35 -> println("Молодость")
                in 36..60 -> println("Зрелость")
                in 61..74 -> println("Пожилой возраст")
                in 75..90 -> println("Старческий возраст")
                in 90..100 -> println("Долгожители")
            }
        }
        else{
            println("Возраст пишется в пределах от 0 до 100")
        }

    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}