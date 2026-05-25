package session06;

import java.util.Scanner;

public class Bai2 {
    //menu
    public static void menu() {
        System.out.println("********** QUẢN LÝ NGƯỜI DÙNG **********");
        System.out.println("1. Nhập thông tin người dùng");
        System.out.println("2. Chuẩn hóa họ tên");
        System.out.println("3. Kiểm tra email hợp lệ");
        System.out.println("4. Kiểm tra số điện thoại hợp lệ");
        System.out.println("5. Kiểm tra mật khẩu hợp lệ");
        System.out.println("6. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }
    //họ tên
    public static String inputFullName(Scanner sc) {
        System.out.print("Nhâp họ và tên: ");
        return sc.nextLine();
    }
    public static String inputEmail(Scanner sc) {
        System.out.print("Nhập email: ");
        return sc.nextLine();
    }
    public static String inputPhone(Scanner sc) {
        System.out.print("Nhập số điện thoại: ");
        return sc.nextLine();
    }
    public static String inputPassword(Scanner sc) {
        System.out.print("Nhập mật khẩu: ");
        return sc.nextLine();
    }

    //Chuẩn hóa họ tên
    public static String normalizeName(String fullName) {
        fullName = fullName.trim();

        String[] words = fullName.split("\\s+");

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            sb.append(word.substring(0,1).toUpperCase()).append(word.substring(1).toLowerCase());

            if (i != words.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    // Kiểm tra email hợp lệ
    public static boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9+_.-]+$";
        return email.matches(regex);
    }

    //Kiểm tra số điện thoại hợp lệ
    public static boolean isValidPhone(String phone) {
        String regex = "^(03|05|07|08|09)\\d{8}$";
        return phone.matches(regex);
    }

    //Kiểm tra mật khâu hợp lệ
    public static boolean isValidPassword(String password) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";
        return password.matches(regex);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fullName = "";
        String email = "";
        String phone = "";
        String password = "";

        int choice;
        do {
            menu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    fullName = inputFullName(sc);
                    email = inputEmail(sc);
                    phone = inputPhone(sc);
                    password = inputPassword(sc);
                    System.out.println("Nhập thông tin thành công");
                    break;
                case 2:
                    System.out.println("Họ tên chuẩn hóa: " + normalizeName(fullName));
                    break;
                case 3:
                    if (isValidEmail(email)) {
                        System.out.println("Email hợp lệ");
                    } else {
                        System.out.println("Email không hợp lệ");
                    }
                    break;
                case 4:
                    if (isValidPhone(phone)) {
                        System.out.println("SDT hợp lệ");
                    } else {
                        System.out.println("SDT không hợp lệ");
                    }
                    break;
                case 5:
                    if (isValidPassword(password)) {
                        System.out.println("Mật khẩu hợp lệ");
                    } else {
                        System.out.println("Mật khẩu không hợp lệ");
                    }
                    break;
                case 6:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }

}
