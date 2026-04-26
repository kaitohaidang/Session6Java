package org.example;

import java.util.Scanner;

public class QuanLyNguoiDung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hoTen = "", email = "", sdt = "", pass = "";
        boolean daNhap = false;
        int luaChon;

        do {
            System.out.println("\n****************** quan li nguoi dung ******************");
            System.out.println("1. nhap thong tin ");
            System.out.println("2. chuan hoa ho ten");
            System.out.println("3. kiem tra email");
            System.out.println("4. kiem tra so dien thoai");
            System.out.println("5. kiem tra pass");
            System.out.println("6. thoat");
            System.out.print("lua chon cua ban: ");

            luaChon = sc.nextInt();
            sc.nextLine();

            switch (luaChon) {
                case 1:
                    System.out.println("Nhap Thong Tin");
                    System.out.println("Nhap Ho Va Ten :");
                    hoTen=sc.nextLine();
                    System.out.println("Nhap email :");
                    sdt=sc.nextLine();
                    System.out.println("Nhap mat khau :");
                    pass=sc.nextLine();
                    daNhap=true;
                    System.out.println("Da luu thong tin thanh cong");
                    break;

                case 2:
                    if (!daNhap)
                        System.out.println("Vui long nhap thong tin nguoi dung");
                    else {
                        hoTen=hoTen.trim();
                        String[] s=hoTen.split("\\s+");
                        StringBuilder stringBuilder= new StringBuilder();
                        for (String x : s) {
                            if (!x.isEmpty()) {
                                String chuCaiDau = x.substring(0, 1).toUpperCase();
                                String phanConLai = x.substring(1).toLowerCase();
                                stringBuilder.append(chuCaiDau).append(phanConLai).append(" ");
                            }
                        }
                        hoTen = s.toString().trim();
                        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
                    }
                    break;
                case 3:

                        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
                        if (email.matches(emailRegex)) {
                            System.out.println("email '" + email + "hop le");
                        } else {
                            System.out.println("email '" + email + "' khong hop le");
                        }

                    break;

                case 4:

                        String sdtRegex = "^0[35789]\\d{8}$";
                        if (sdt.matches(sdtRegex)) {
                            System.out.println("so dien thoai '" + sdt + "' hop le.");
                        } else {
                            System.out.println("so dien thoai'" + sdt + "' khong hop le ");
                        }

                    break;

                case 5:
                        String matKhauRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
                        if (pass.matches(matKhauRegex)) {
                            System.out.println("pass hop le");
                        } else {
                            System.out.println("pass khong hop le");

                    }
                    break;
                case 6:
                    System.out.println("Chuong tinh da thoat");
                    break;
                default:
                    System.out.println("lua chon khong hop le");
            }
        } while (luaChon != 6);


    }
}