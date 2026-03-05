package Bai1;

import java.util.*;
import java.text.DecimalFormat;

public class Bai1 {
    static void sortDesc(List<Double> a) {
        int n = a.size();
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (a.get(j) > a.get(maxIdx)) {
                    maxIdx = j;
                }
            }
            if (maxIdx != i) {
                double tmp = a.get(i);
                a.set(i, a.get(maxIdx));
                a.set(maxIdx, tmp);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.0");

        System.out.print("Nhap N: ");
        if (!sc.hasNextInt()) {
            System.out.println("So luong khong hop le");
            return;
        }
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("So luong khong hop le");
            return;
        }

        List<Double> fees = new ArrayList<>();
        System.out.println("Nhap " + N + " phi van chuyen :");
        for (int i = 0; i < N; i++) {
            if (!sc.hasNextDouble()) {
                System.out.println("Du lieu phi khong hop le");
                return;
            }
            fees.add(sc.nextDouble());
        }

        // min, max
        double min = fees.get(0);
        double max = fees.get(0);

        // tổng, trung bình
        double sum = 0.0;

        // đếm hoả tốc (>= 50)
        int expressCount = 0;

        for (int i = 0; i < fees.size(); i++) {
            double x = fees.get(i);
            if (x < min) min = x;
            if (x > max) max = x;
            sum += x;
            if (x >= 50.0) expressCount++;
        }

        double avg = sum / N;

        // danh sách mức phí duy nhất, giảm dần
        Set<Double> uniqueSet = new HashSet<>();
        for (int i = 0; i < fees.size(); i++) {
            uniqueSet.add(fees.get(i));
        }

        List<Double> uniqueList = new ArrayList<>(uniqueSet);
        sortDesc(uniqueList);

        System.out.println("Min: " + df.format(min));
        System.out.println("Max: " + df.format(max));
        System.out.println("Tong doanh thu phi: " + df.format(sum));
        System.out.println("Phi trung binh moi don: " + df.format(avg));

        System.out.print("Cac muc phi duy nhat: ");
        for (int i = 0; i < uniqueList.size(); i++) {
            System.out.print(df.format(uniqueList.get(i)));
            if (i < uniqueList.size() - 1) System.out.print(" ");
        }
        System.out.println();

        System.out.println("So don hoả toc (phi >= 50): " + expressCount);
    }
}