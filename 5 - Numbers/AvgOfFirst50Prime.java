package com.Numbers;

public class AvgOfFirst50Prime {

    public static int factor(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                count++;   
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int sum = 0;
        int primeCount = 0;

        for (int k = 1; primeCount < 50; k++) {
            if (factor(k) == 2) {   // prime check
                sum += k;
                primeCount++;
                System.out.println(k);
            }
        }

        double avg = (double) sum / 50;
        System.out.println("Average of first 50 primes = " + avg);
    }
}