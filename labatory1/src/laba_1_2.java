import java.util.Arrays;
import java.util.Scanner;


/// ушло 1.5 часа. код легкий, базовая in-place замена, алгоритм двух указателей. узнал про форматирование
/// входной стринг в массив инт.

public class laba_1_2 {

//    public static void main(String[] args){
//
//        try(Scanner scan = new Scanner(System.in)){
//
//            System.out.println("vvedy int[] arr (через пробел) ");
//            String vvod = scan.nextLine();
//            System.out.println("vvedy delete val");
//            Integer val = scan.nextInt();
//
//            int[] arr = Arrays.stream(vvod.split(" "))
//                    .mapToInt(Integer::parseInt)
//                    .toArray();
//
//            int newLen = removeValInPlace(arr, val);
//            System.out.println("newLen: " + newLen);
//
//        }
//
//    }
//
//    private static int removeValInPlace(int[] arr, int val){
//
//        int right =arr.length - 1;
//        int left =0;
//
//        while (left<= right){
//            if (arr[left]==val){
//                arr[left]= arr[right];
//                --right;
//            }
//            else{
//                ++left;
//            }
//        }
//        return left;
//    }


    /// х час. дип сик: ввод обезопасить и алгоритмом сохранить порядок элементов в массиве

    public static void main(String[] args) {


        try (
                Scanner scan = new Scanner(System.in)) {

            boolean vvodIsNotCorrect = true;
            while (vvodIsNotCorrect) {

                System.out.println("vvedy int[] arr (через пробел) ");
                String vvod = scan.nextLine();
                System.out.println("vvedy delete val");
                try(Integer val = scan.nextInt())
                    catch exception1


                try(int[] arr = Arrays.stream(vvod.trim().split("\\s+"))
                        .mapToInt(Integer::parseInt)
                        .toArray())
                catch exception2

                if (exception1){
                    System.out.println("введи массив только из цифр заново");
                }
                else if(exception2){
                    System.out.println("введи удаляемое число заново");
                }
                else if(exception1 && exception2){
                    System.out.println("введи всё заново");
                }
                else vvodIsNotCorrect=false;

                int newLen = removeValInPlace(arr, val);
                System.out.println("newLen: " + newLen);
//            System.out.println("массив"+ Arrays.toString(Arrays.copyOf(arr, newLen)));

            }
        }

    }

    private static int removeValInPlace(int[] arr, int val) {

        int right = arr.length - 1;
        int left = 0;

        while (left <= right) {
            if (arr[left] == val) {
                arr[left] = arr[right];
                --right;
            } else {
                ++left;
            }
        }
        return left;
    }
}
