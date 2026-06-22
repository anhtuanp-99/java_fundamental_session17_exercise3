package main.java.com.library.util;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Lớp tiện ích nhập dữ liệu từ bàn phím.
 */
public class InputHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int n = Integer.parseInt(scanner.nextLine().trim());
                if (n >= min && n <= max) return n;
                System.out.printf("Vui lòng nhập số từ %d đến %d.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
            }
        }
    }

    public static String readString(String prompt, boolean required) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!required || !input.isEmpty()) return input;
            System.out.println("Trường này không được để trống!");
        }
    }

    public static BigDecimal readBigDecimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return new BigDecimal(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ (ví dụ: 350000)!");
            }
        }
    }

    public static void closeScanner() {
        scanner.close();
    }
}