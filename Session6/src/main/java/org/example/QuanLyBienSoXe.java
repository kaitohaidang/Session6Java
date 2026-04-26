package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class QuanLyBienSoXe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSach = new ArrayList<>();
        int luaChon;

        do {
            System.out.println("\n****************** QUẢN LÝ BIỂN SỐ XE ******************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập số lượng biển số xe muốn thêm: ");
                    int n = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số thứ " + (i + 1) + " (VD: 30F-123.45): ");
                        String bs = sc.nextLine();
                        danhSach.add(bs);
                    }
                    System.out.println("Thêm thành công!");
                    break;
                case 2:
                    if (danhSach.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("Danh sách biển số xe:");
                        for (String bs : danhSach) {
                            System.out.println(bs);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập biển số xe cần tìm: ");
                    String bsTimKiem = sc.nextLine();
                    boolean timThay = false;
                    for (String bs : danhSach) {
                        if (bs.equals(bsTimKiem)) {
                            System.out.println("Đã tìm thấy: " + bs);
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay) {
                        System.out.println("Không tìm thấy biển số này.");
                    }
                    break;
                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm : ");
                    String maTinh = sc.nextLine();
                    boolean coTinh = false;
                    System.out.println("Các biển số thuộc tỉnh " + maTinh + ":");
                    for (String bs : danhSach) {
                        if (bs.startsWith(maTinh)) {
                            System.out.println(bs);
                            coTinh = true;
                        }
                    }
                    if (!coTinh) {
                        System.out.println("Không có biển số nào thuộc mã tỉnh này");
                    }
                    break;
                case 5:
                    if (danhSach.isEmpty()) {
                        System.out.println("Danh sách trống, không thể sắp xếp!");
                    } else {
                        Collections.sort(danhSach);
                        System.out.println("Đã sắp xếp danh sách tăng dần.");
                    }
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 6!");
            }
        } while (luaChon != 6);

        sc.close();
    }
}