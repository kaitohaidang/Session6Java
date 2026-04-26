package org.example;

import java.util.Scanner;

public class QuanLiDiemSv {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] diemSV = new double[100];
        int n = 0;
        int luaChon;
        do {
            System.out.println("\n******************Quan Li Diem Sinh Vien******************");
            System.out.println("1. Nhap ds diem sv");
            System.out.println("2. In ds diem sv");
            System.out.println("3. Tinh diem tb cua cac sv");
            System.out.println("4. tim diem cao nhat va thap nhat");
            System.out.println("5.dem so luong sinh vien dat va truot");
            System.out.println("6. sap xep diem tang dan");
            System.out.println("7. thong ke so luong gioi va xuat sac");
            System.out.println("8. thoat");
            System.out.print("lua chon cua ban: ");

            luaChon = sc.nextInt();
    switch (luaChon) {
            case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    n = sc.nextInt();
                    diemSV = new double[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                        diemSV[i] = sc.nextDouble();
                    }
                    break;

            case 2:
                    if (diemSV == null || n == 0) {
                        System.out.println("Vui lòng nhập danh sách điểm trước!");
                    } else {
                        System.out.print("Danh sách điểm: ");
                        for (int i = 0; i < n; i++) {
                            System.out.print(diemSV[i] + "  ");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    if (diemSV != null && n > 0) {
                        double tong = 0;
                        for (int i = 0; i < n; i++) {
                            tong += diemSV[i];
                        }
                        System.out.println("Điểm trung bình của các sinh viên: " + (tong / n));
                    }
                    break;

        case 4:
                    if (diemSV != null && n > 0) {
                        double max = diemSV[0];
                        double min = diemSV[0];
                        for (int i = 1; i < n; i++) {
                            if (diemSV[i] > max) max = diemSV[i];
                            if (diemSV[i] < min) min = diemSV[i];
                        }
                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

            case 5:
                    if (diemSV != null && n > 0) {
                        int dat = 0, truot = 0;
                        for (int i = 0; i < n; i++) {
                            if (diemSV[i] >= 5.0) dat++;
                            else truot++;
                        }
                        System.out.println("Số lượng sinh viên đạt: " + dat);
                        System.out.println("Số lượng sinh viên trượt: " + truot);
                    }
                    break;

                case 6:
                    if (diemSV != null && n > 0) {
                        for (int i = 0; i < n - 1; i++) {
                            for (int j = 0; j < n - 1 - i; j++) {
                                if (diemSV[j] > diemSV[j + 1]) {
                                    double temp = diemSV[j];
                                    diemSV[j] = diemSV[j + 1];
                                    diemSV[j + 1] = temp;
                                }
                            }
                        }
                        System.out.println("Đã sắp xếp điểm tăng dần. Bấm phím 2 để in danh sách xem lại.");
                    }
                    break;

                case 7:
                    if (diemSV != null && n > 0) {
                        int gioi = 0, xuatSac = 0;
                        for (int i = 0; i < n; i++) {
                            if (diemSV[i] >= 9.0) xuatSac++;
                            else if (diemSV[i] >= 8.0) gioi++;
                        }
                        System.out.println("Số lượng sinh viên giỏi: " + gioi);
                        System.out.println("Số lượng sinh viên xuất sắc: " + xuatSac);
                    }
                    break;

                case 8:
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng nhập từ 1 đến 8!");
            }
        } while (luaChon != 8);

    }
}