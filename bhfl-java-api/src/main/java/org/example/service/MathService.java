package org.example.service;

import java.util.*;

public class MathService {

    public static List<Integer> fibonacci(int n) {
        List<Integer> result = new ArrayList<>();
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            result.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        return result;
    }

    public static List<Integer> primes(List<Integer> nums) {
        List<Integer> result = new ArrayList<>();
        for (int n : nums) {
            if (isPrime(n))
                result.add(n);
        }
        return result;
    }

    private static boolean isPrime(int n) {
        if (n < 2)
            return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0)
                return false;
        return true;
    }

    public static int hcf(List<Integer> nums) {
        if (nums == null || nums.isEmpty())
            return 0; // Robustness
        int res = nums.get(0);
        for (int n : nums)
            res = gcd(res, n);
        return res;
    }

    public static int lcm(List<Integer> nums) {
        if (nums == null || nums.isEmpty())
            return 0; // Robustness
        int res = nums.get(0);
        for (int n : nums)
            res = (res * n) / gcd(res, n);
        return res;
    }

    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
