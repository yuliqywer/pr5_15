fun main(){
    try{
        var m=0
        var n=0
        var Valid = false
        while(!Valid){
            println("Введите вес первого пакета: ")
            val in1 = readln()
            try{
                m = in1.toInt()
                if(m>=0){
                    Valid = true
                }
                else{
                    println("Неправильный вес первого пакета")
                }
            } catch (e:NumberFormatException){
                println("Неверный формат данных, введите целое число")
            }
        }
        Valid = false
        while(!Valid){
            println("Введите вес второго пакета: ")
            val in2 = readln()
            try{
                n = in2.toInt()
                if(n>=0){
                    Valid = true
                }
                else{
                    println("Неправильный вес второго пакета")
                }
            } catch (e:NumberFormatException){
                println("Неверный формат данных, введите целое число")
            }
        }
        when{
            m > n -> println("Первый пакет тяжелее")
            n > m -> println("Второй пакет тяжелее")
            else -> println("Оба весят одинаково")
        }
    }
    catch (e:NumberFormatException){
        println("Неверный формат данных")
    }
}