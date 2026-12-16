package org.example;


public class Main {
    public static int maxSubarraySumMethod1(int[] a){
        int maxSum = 0;

        for (int i = 0; i < a.length; i++) {
            int currentSum = 0;

            for (int j = i; j < a.length; j++) {
                currentSum += a[j];

                if (currentSum > maxSum) {
                    maxSum = currentSum;
                }
            }
        }
        return maxSum;
    }

    public static int maxSubarraySumMethod2(int[] a){
        int maxSum = a[0];
        int currentSum = a[0];

        for (int i = 1; i < a.length; i++) {

            //Использовал алгоритм Кадане
            if (currentSum + a[i] > a[i]) {
                currentSum = currentSum + a[i];
            } else {
                currentSum = a[i];
            }
            //Если будет 0 в массиве то он его скипнет, ведь нам нужен не максимальный субмассив а максимальная сумма, на сумму ноль не влияет

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println("Max sum (Method 1) = " + maxSubarraySumMethod1(a));
        System.out.println("Max sum (Method 2) = " + maxSubarraySumMethod2(a));
    }
}