package com.chitkara.bfhl.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BFHLService {

    public List<Integer> fibonacci(int n) {
        List<Integer> fib = new ArrayList<>();
        if (n >= 0) fib.add(0);
        if (n >= 1) fib.add(1);

        for (int i = 2; i <= n; i++) {
            fib.add(fib.get(i - 1) + fib.get(i - 2));
        }
        return fib;
    }

    public List<Integer> getPrimes(List<Integer> arr) {
        return arr.stream().filter(this::isPrime).collect(Collectors.toList());
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public int hcf(List<Integer> arr) {
        return arr.stream().reduce(this::gcd).orElse(0);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int lcm(List<Integer> arr) {
        return arr.stream().reduce(this::lcmTwo).orElse(0);
    }

    private int lcmTwo(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
