package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StringBuilderExmpl {
    public static void main(String[] args) {
            String str1 = "Hello"; //неизменяемый объект
            String str2 = " my";
            String str3 = " friend.";

            String strAll = str1+str2+str3; //создается два доп. объекта, расходуется много памяти, нужно использовать StringBuilder
            System.out.println(strAll);

            StringBuilder sb = new StringBuilder("Hello");
            sb.append(" my").append(" friend");
            System.out.println(sb.toString());
    }
}