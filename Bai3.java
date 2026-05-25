package session06;

import java.util.Arrays;
import java.util.Scanner;

public class Bai3 {
    //menu
    public static void menu () {
        System.out.println("\n************* QUẢN LÝ BIỂN SỐ XE *************");
        System.out.println("1. Thêm các biển số xe");
        System.out.println("2. Hiển thị danh sách biển số xe");
        System.out.println("3. Tìm kiếm biển số xe");
        System.out.println("4. Tìm biển số xe theo mã tỉnh");
        System.out.println("5. Sắp xếp biển số xe tăng dần");
        System.out.println("6. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    //Kiểm tra biển số hợp lệ
    public static boolean isValidPlate (String plate) {
        String regex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";
        return plate.matches(regex);
    }
    //Thêm các biển số xe
    public static void addlicensePlates(String[] arr, Scanner sc) {
        for (int i = 0; i < arr.length ; i++) {
           do {
               System.out.println("Nhập biển số xe thứ " + (i + 1) + ": ");
               arr[i] = sc.nextLine();

               if(!isValidPlate(arr[i])) {
                   System.out.println("Biển số k hợp lệ");
               }
           }while (!isValidPlate(arr[i]));

        }
        System.out.println("Thêm biển số xe thành công!");
    }
    // Hiển thị danh sách biển số xe
    public static void outputLicensePlates(String[] arr) {
        System.out.println("Danh sách biển số xe: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println((i+1) + ". " + arr[i]);
        }
    }

    //Tìm kiếm biển số xe
    public static void searchLicensePlates (String[] arr, Scanner sc ) {
        System.out.print("Nhập biển số xe cần tìm: ");
        String key = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i].equalsIgnoreCase(key)) {
                System.out.println("Tìm thấy biển số: " +arr[i]);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy biển số xe" + key);
        }
    }

    //Tìm kiếm biển số xe theo mã tỉnh
    public static void seacrchProvinceCode (String[] arr, Scanner sc) {
        System.out.println("Nhập mã tỉnh cần tìm");
        String key = sc.nextLine();

        boolean found = false;
        System.out.println("Các biển số xe thuộc mã tỉnh: " + key + ":");
        for (int i = 0; i < arr.length; i++) {
            if(arr[i].startsWith(key)) {
                System.out.println("- " + arr[i]);
                found = true;
            }
        }
        if(!found) {
            System.out.println("Không có biển số xe thuộc mã tỉnh: " + key);
        }
    }

    //Sắp xếp biển số tăng dần
    public static void sortLicensePlates (String[] arr) {
        Arrays.sort(arr);
        System.out.println("Đã sắp xếp biển số tăng dần");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] licensePlates = null;
        int choice;
        do {
            menu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập số lượng biển số xe: ");
                    int n = Integer.parseInt(sc.nextLine());

                    licensePlates = new String[n];
                    addlicensePlates(licensePlates,sc);
                    break;
                case 2:
                    outputLicensePlates(licensePlates);
                    break;
                case 3:
                    searchLicensePlates(licensePlates,sc);
                    break;
                case 4:
                    seacrchProvinceCode(licensePlates,sc);
                    break;
                case 5:
                    sortLicensePlates(licensePlates);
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
