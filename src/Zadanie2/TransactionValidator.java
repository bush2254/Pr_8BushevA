package Zadanie2;

public class TransactionValidator {
    // объявите константы
    static  final double  MIN_VALUE  = 1.0;
    static final double  MAX_VALUE  = 5000.0;
    // объявите метод isValidAmount()

    public static boolean isValidAmount(double amount){
        if (amount < MAX_VALUE ){
            System.out.println("Минимальная сумма перевода: " + MIN_VALUE + " р. Попробуйте ещё раз!");
           return false;
        }
        if (amount > MAX_VALUE ){
            System.out.println("Максимальная сумма перевода: " + MAX_VALUE  + " р. Попробуйте ещё раз!");
            return false;
        }
        return true;
    }
    // внутри метода добавьте проверки на минимальную и максимальную сумму перевода


}

