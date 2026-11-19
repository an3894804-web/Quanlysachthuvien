import java.util.ArrayList;
import java.util.Scanner;

public class BTT9 {

    // ===== Lớp cha =====
    static abstract class Sach {
        protected String maSach;
        protected int ngay, thang, nam;
        protected double donGia;
        protected int soLuong;
        protected String nhaXuatBan;

        public void nhap(Scanner sc) {
            System.out.print("Ma sach: ");
            maSach = sc.nextLine();

            System.out.print("Ngay nhap (ngay thang nam, cach nhau dau cach): ");
            String[] d = sc.nextLine().trim().split("\\s+");
            ngay = Integer.parseInt(d[0]);
            thang = Integer.parseInt(d[1]);
            nam = Integer.parseInt(d[2]);

            System.out.print("Don gia: ");
            donGia = Double.parseDouble(sc.nextLine().trim());

            System.out.print("So luong: ");
            soLuong = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Nha xuat ban: ");
            nhaXuatBan = sc.nextLine();
        }

        public abstract double thanhTien();

        public abstract String loai();

        public void xuat() {
            System.out.print("Ma sach: " + maSach
                    + " | Ngay nhap: " + ngay + "/" + thang + "/" + nam
                    + " | Don gia: " + donGia
                    + " | So luong: " + soLuong
                    + " | NXB: " + nhaXuatBan);
        }

        public double getDonGia() { return donGia; }
        public String getNhaXuatBan() { return nhaXuatBan; }
    }

    // ===== Sách giáo khoa =====
    static class SachGiaoKhoa extends Sach {
        private String tinhTrang; // "moi" hoac "cu"

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            do {
                System.out.print("Tinh trang (moi/cu): ");
                tinhTrang = sc.nextLine().trim().toLowerCase();
            } while (!tinhTrang.equals("moi") && !tinhTrang.equals("cu"));
        }

        @Override
        public double thanhTien() {
            if (tinhTrang.equals("moi")) return soLuong * donGia;
            return soLuong * donGia * 0.5;
        }

        @Override
        public String loai() { return "Sach giao khoa"; }

        @Override
        public void xuat() {
            super.xuat();
            System.out.println(" | Tinh trang: " + tinhTrang
                    + " | Thanh tien: " + thanhTien());
        }
    }

    // ===== Sách tham khảo =====
    static class SachThamKhao extends Sach {
        private double thue;

        @Override
        public void nhap(Scanner sc) {
            super.nhap(sc);
            System.out.print("Thue: ");
            thue = Double.parseDouble(sc.nextLine().trim());
        }

        @Override
        public double thanhTien() {
            return soLuong * donGia + thue;
        }

        @Override
        public String loai() { return "Sach tham khao"; }

        @Override
        public void xuat() {
            super.xuat();
            System.out.println(" | Thue: " + thue
                    + " | Thanh tien: " + thanhTien());
        }
    }

    // ===== Chương trình chính =====
    static ArrayList<Sach> ds = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void nhapDanhSach() {
        System.out.print("Nhap so luong sach: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Sach thu " + (i + 1) + " ---");
            System.out.print("1. Sach giao khoa\n2. Sach tham khao\nChon loai: ");
            int chon = Integer.parseInt(sc.nextLine().trim());
            Sach s = (chon == 1) ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhap(sc);
            ds.add(s);
        }
    }

    static void xuatDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (Sach s : ds) {
            System.out.print("[" + s.loai() + "] ");
            s.xuat();
        }
    }

    static void tongThanhTienTungLoai() {
        double tongGK = 0, tongTK = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tongGK += s.thanhTien();
            else tongTK += s.thanhTien();
        }
        System.out.println("Tong thanh tien sach giao khoa: " + tongGK);
        System.out.println("Tong thanh tien sach tham khao: " + tongTK);
    }

    static void trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) System.out.println("Khong co sach tham khao nao!");
        else System.out.println("Trung binh cong don gia sach tham khao: " + tong / dem);
    }

    static void xuatSGKCuaNXB() {
        System.out.print("Nhap nha xuat ban X: ");
        String nxb = sc.nextLine().trim();
        boolean co = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                s.xuat();
                co = true;
            }
        }
        if (!co) System.out.println("Khong co sach giao khoa cua NXB " + nxb);
    }

    public static void main(String[] args) {
        int chon;
        do {
            System.out.print("\n===== QUAN LY SACH THU VIEN =====\n"
                    + "1. Nhap danh sach sach\n"
                    + "2. Xuat danh sach sach\n"
                    + "3. Tong thanh tien tung loai\n"
                    + "4. Trung binh cong don gia sach tham khao\n"
                    + "5. Xuat sach giao khoa cua NXB X\n"
                    + "0. Thoat\n"
                    + "Chon: ");
            chon = Integer.parseInt(sc.nextLine().trim());
            switch (chon) {
                case 1: nhapDanhSach(); break;
                case 2: xuatDanhSach(); break;
                case 3: tongThanhTienTungLoai(); break;
                case 4: trungBinhDonGiaThamKhao(); break;
                case 5: xuatSGKCuaNXB(); break;
            }
        } while (chon != 0);
    }
}