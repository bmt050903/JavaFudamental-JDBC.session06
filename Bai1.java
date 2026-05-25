package session06;

import java.util.Arrays;
import java.util.Scanner;

public class Bai1 {
    //Menu Quản lý điểm sinh viên
    public static void menu() {
        System.out.println("************* QUẢN LÝ ĐIỂM SV *************");
        System.out.println("1. Nhập danh sách điểm sinh viên");
        System.out.println("2. In danh sách điểm");
        System.out.println("3. Tính điểm trung bình");
        System.out.println("4. Tìm điểm cao nhất và thấp nhất");
        System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
        System.out.println("6. Sắp xếp điểm tăng dần");
        System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
        System.out.println("8. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    //nhập danh sách điểm
    public static void inputScore(double[] arr, Scanner sc) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
            arr[i] = Double.parseDouble(sc.nextLine());
        }
    }


    //in danh sách điểm
    public static void outputScore(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Sinh viên " + (i + 1) + ": " + arr[i]);
        }
    }

    //điểm trung bình
    public static void avgScore(double[] arr) {
        double sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double avg = sum / arr.length;
        System.out.println("Điểm trung bình: " + avg);
    }

     //Tìm điểm cao nhất thấp nhất
    public static void maxMinScore(double[] arr) {
        double maxScore = arr[0];
        double minScore = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxScore) {
                maxScore = arr[i];
            }

            if(arr[i] < minScore){
                minScore = arr[i];
            }
        }

        System.out.println("Điểm cao nhất: " + maxScore);
        System.out.println("Điểm thấp nhất: " + minScore);
    }

    //Đếm số lượng sinh viên đạt và trượt
    public static void countPassFail (double[] arr) {
        int pass = 0;
        int fail = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 5) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Số lượng sinh viên đạt: " + pass);
        System.out.println("Số lượng sinh viên trượt: " + fail);
    }

    //Sắp xếp điểm tăng dần
    public static void sortScore(double[] arr) {
        Arrays.sort(arr);
        System.out.println("Đã sắp xếp điểm tăng dần");
    }

    //Thống kê số lượng sinh viên giỏi và xuất sắc
    public static void countScoreGE(double[] arr) {
        int countGE = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 8 ) {
                countGE++;
            }
         }
        System.out.println("Số lượng sinh viên giỏi và xuất sắc: " + countGE);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());

        double[] scores  = new double[n];

        int choice;
        do {
            menu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    inputScore(scores,sc);
                    break;
                case 2:
                    System.out.println("Danh sách điểm sinh viên: ");
                    outputScore(scores);
                    break;
                case 3:
                    avgScore(scores);
                    break;
                case 4:
                    maxMinScore(scores);
                    break;
                case 5:
                    countPassFail(scores);
                    break;
                case 6:
                    sortScore(scores);
                    break;
                case 7:
                    countScoreGE(scores);
                    break;
                case 8:
                    System.out.println("Thoát");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 8);
    }
}
