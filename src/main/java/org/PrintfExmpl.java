package org;

public class PrintfExmpl {
    public static void main(String[] args) {
        System.out.printf("Hello %10s \n", "friend"); //строки, 10 - добавляет пробелы если меньше символов перед строкой
        System.out.printf("Hello %10s \n", "friend");

        System.out.printf("Hello %d \n", 55);
        System.out.printf("Hello %.2f \n", 55.555555);//после запятой будет два знака+округление
    }
}
