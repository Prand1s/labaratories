import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class laba_1_1 {
    //3 ЧАСА УШЛО НА ЭТУ ЛАБУ, вспоминал. вспомнил, как программировать.
    /// Псевдокод:
    /// 1)берем строку из скобок от пользователя
    /// 2)бежим по этой строчке
    /// 2.1) пока бег, пихаем все открывающие скобки в стек
    /// 2.2) пока бег, при встрече с закрывающей смотрим на последнюю
    /// добавленную скобку в стеке открывающих
    /// 2.3) если открывающие при раскрутке стека по типу
    /// скобки совпдают с закрывающими, то ретерн тру
    /// 2.4) хоть одна не совпдает или не все есть, то ретерн  фолс
    ///
    /// задача: написать первый джава код и привыкнуть к многословному индексу
    ///

    public static void main(String[] args) {

        //сам 2 часа

//        Scanner brackets = new Scanner(System.in);
//        System.out.print("vvedi skobi:");
//        String vvod = brackets.nextLine();
//        ArrayDeque<Character> stackBrackets = new ArrayDeque<>();
//
//        for (int i = 0; i < vvod.length(); ++i) {
//            char c = vvod.charAt(i);
//            switch (c) {
//                case '(', '[', '{' -> stackBrackets.push(c);
//
//                case ')', ']', '}' -> {
//                    if (stackBrackets.isEmpty()) {
//                        i = vvod.length();
//                        System.out.println("false");
//                    } else {
//                        char _c = stackBrackets.peekFirst();
//                        if ((_c == '(') && (c == ')')) {
//                            stackBrackets.removeFirst();
//                        } else if ((_c == '[') && (c == ']')) {
//                            stackBrackets.removeFirst();
//                        } else if ((_c == '{') && (c == '}')) {
//                            stackBrackets.removeFirst();
//                        }
//                        else{
//                            i = vvod.length();
//                            System.out.println("false");
//                        }
//
//
//                    }
//                }
//
//            }
//
//
//        }
//        if (stackBrackets.size() > 0) {
//            System.out.println("false");
//
//        } else {
//            System.out.println("true");
//        }


        //ближе к идеалу от дипсика. переписал слегка за час. добавил защиту от утечки скана и принцип солид

        try (Scanner brackets = new Scanner(System.in)) {
            System.out.print("vvedi skobi:");
            String vvod = brackets.nextLine();

            boolean result = isValid(vvod);
            System.out.println(result);
        }
    }


    private static boolean isValid(String str) {
        if (str == null) return false;

        Deque<Character> stackBrackets = new ArrayDeque<>();

        for (char s : str.toCharArray()) {

            switch (s) {
                case '(', '[', '{' -> stackBrackets.push(s);

                case ')', ']', '}' -> {
                    if (stackBrackets.isEmpty()) {
                        return false;
                    } else {
                        char S = stackBrackets.pop();
                        if (!((S == '(') && (s == ')') ||
                                (S == '[') && (s == ']') ||
                                (S == '{') && (s == '}')))
                            return false;
                    }


                }
            }

        }
        return stackBrackets.isEmpty();

    }

}
