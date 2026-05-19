

import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {
    public static double divide(int a, int b) throws ArithmeticException{
//        if (b == 0) {
//            throw new ArithmeticException();
//        }
        return a / b;

    }

    public static void main(String[] args) {
        try (Scanner scr = new Scanner(System.in)) {

            System.out.print("Введите первое число: ");
            int a = scr.nextInt();
            System.out.print("Введите первое число: ");
            int b = scr.nextInt();
            System.out.println(divide(a,b));
            divide(a, b);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль запрещено!");
        } catch (InputMismatchException e) {
            System.out.println("Введите корректное число!");
        }


    }
}



//Задача: Создать калькулятор деления с обработкой исключений.
//Требования:
//Создать класс Calculator с методом:
//public static double divide(int a, int b) throws ArithmeticException
//
//Метод делит a на b.
//Если b == 0, выбрасывает ArithmeticException.


//В main:
//
//Запросить у пользователя два числа.
//Вызвать метод divide.
//Обернуть вызов в try-catch:
//Поймать ArithmeticException и вывести сообщение "Деление на ноль запрещено!".
//        Поймать InputMismatchException, если введены не числа, и вывести "Введите корректное число!".
