package bai2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductCategory {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        if (input.trim().isEmpty()) {
            System.out.println("Lỗi: Chuỗi không hợp lệ");
            return;
        }

        String[] categories = input.split(",");

        Map<String, Integer> map = new HashMap<>();

        for (String c : categories) {
            String category = c.trim().toLowerCase();

            if (map.containsKey(category)) {
                map.put(category, map.get(category) + 1);
            } else {
                map.put(category, 1);
            }
        }

        boolean first = true;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (!first) {
                System.out.print(",");
            }
            System.out.print(entry.getKey() + ":" + entry.getValue());
            first = false;
        }
        System.out.println();

        String search = sc.nextLine().toLowerCase();

        int result = map.getOrDefault(search, 0);

        System.out.println("Search \"" + search + "\":" + result);
    }
}