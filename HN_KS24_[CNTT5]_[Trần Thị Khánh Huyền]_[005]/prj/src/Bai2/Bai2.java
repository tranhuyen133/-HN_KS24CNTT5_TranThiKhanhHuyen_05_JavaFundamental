package Bai2;

import java.util.*;

public class Bai2 {
    static void sortAsc(List<String> a) {
        int n = a.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (a.get(j).compareTo(a.get(minIdx)) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                String tmp = a.get(i);
                a.set(i, a.get(minIdx));
                a.set(minIdx, tmp);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap chuoi danh muc : ");
        String line = sc.nextLine().trim();

        if (line.isEmpty()) {
            System.out.println("Chuoi khong hop le");
            return;
        }

        String[] parts = line.split(",");
        Map<String, Integer> countMap = new HashMap<>();

        // Thống kê
        for (int i = 0; i < parts.length; i++) {
            String cat = parts[i].trim();
            if (cat.isEmpty()) continue;
            cat = cat.toLowerCase();

            int old = countMap.getOrDefault(cat, 0);
            countMap.put(cat, old + 1);
        }

        if (countMap.isEmpty()) {
            System.out.println("Chuoi khong hop le");
            return;
        }

        List<String> keys = new ArrayList<>(countMap.keySet());
        sortAsc(keys);

        for (int i = 0; i < keys.size(); i++) {
            String k = keys.get(i);
            System.out.println(k + ":" + countMap.get(k));
        }

        // Tìm số lượng sản phẩm nhièu nhất và ít nhất
        int maxCount = Integer.MIN_VALUE;
        int minCount = Integer.MAX_VALUE;

        for (int i = 0; i < keys.size(); i++) {
            int v = countMap.get(keys.get(i));
            if (v > maxCount) maxCount = v;
            if (v < minCount) minCount = v;
        }

        List<String> mostCats = new ArrayList<>();
        List<String> leastCats = new ArrayList<>();

        for (int i = 0; i < keys.size(); i++) {
            String k = keys.get(i);
            int v = countMap.get(k);
            if (v == maxCount) mostCats.add(k);
            if (v == minCount) leastCats.add(k);
        }

        System.out.print("Most: ");
        for (int i = 0; i < mostCats.size(); i++) {
            System.out.print(mostCats.get(i));
            if (i < mostCats.size() - 1) System.out.print(", ");
        }
        System.out.println();

        System.out.print("Least: ");
        for (int i = 0; i < leastCats.size(); i++) {
            System.out.print(leastCats.get(i));
            if (i < leastCats.size() - 1) System.out.print(", ");
        }
        System.out.println();

        System.out.print("Nhap danh muc can tra cuu: ");
        String search = sc.nextLine().trim().toLowerCase();
        int result = countMap.getOrDefault(search, 0);
        System.out.println("Search \"" + search + "\": " + result);
    }
}