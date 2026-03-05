package bai1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Transport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Lỗi: Số lượng đơn hàng không hợp lệ");
            return;
        }

        List<Double> fees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            fees.add(sc.nextDouble());
        }

        double min = fees.get(0);
        double max = fees.get(0);
        double sum = 0;

        for (double fee : fees) {
            if (fee < min) min = fee;
            if (fee > max) max = fee;
            sum += fee;
        }

        System.out.println("Min: " + min + ", Max:" + max);

        double average = sum / n;
        System.out.println("Average: " + average);

        Set<Double> uniqueFees = new TreeSet<>(Collections.reverseOrder());
        uniqueFees.addAll(fees);

        System.out.print("Unique(Desc): ");
        for (double fee : uniqueFees) {
            System.out.print(fee + " ");
        }
        System.out.println();

        int express = 0;
        for (double fee : fees) {
            if (fee >= 500) {
                express++;
            }
        }

        System.out.println("Express: " + express);
    }
}
