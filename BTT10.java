import java.util.*;

public class BTT10 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Sach> ds = new ArrayList<>();

    static String nhapChuoi(String moTa) { System.out.print(moTa); return sc.nextLine().trim(); }
    static double nhapSo(String moTa)    { return Double.parseDouble(nhapChuoi(moTa)); }

    // ===== Yeu cau 1 =====
    interface IThanhtien {
        public double tinhThanhTien();
    }

    // ===== Yeu cau 2 =====
    static abstract class Sach implements IThanhtien {
        protected String maSach, ngayNhap, nhaXuatBan;
        protected double donGia;
        protected int soLuong;

        void nhap() {
            maSach     = nhapChuoi("Ma sach: ");
            ngayNhap   = nhapChuoi("Ngay nhap (dd/mm/yyyy): ");
            donGia     = nhapSo("Don gia: ");
            soLuong    = (int) nhapSo("So luong: ");
            nhaXuatBan = nhapChuoi("Nha xuat ban: ");
        }

        public String toString() {
            return String.format("Ma: %s | Ngay: %s | Gia: %.0f | SL: %d | NXB: %s",
                    maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        }
    }

    static class SachGiaoKhoa extends Sach {
        private String tinhTrang;

        void nhap() {
            super.nhap();
            do tinhTrang = nhapChuoi("Tinh trang (moi/cu): ").toLowerCase();
            while (!tinhTrang.equals("moi") && !tinhTrang.equals("cu"));
        }

        public double tinhThanhTien() {
            return soLuong * donGia * (tinhTrang.equals("moi") ? 1 : 0.5);
        }

        public String toString() {
            return "[SGK] " + super.toString() + " | " + tinhTrang + " | Thanh tien: " + tinhThanhTien();
        }
    }

    static class SachThamKhao extends Sach {
        private double thue;

        void nhap() { super.nhap(); thue = nhapSo("Thue: "); }

        public double tinhThanhTien() { return soLuong * donGia + thue; }

        public String toString() {
            return "[STK] " + super.toString() + " | Thue: " + thue + " | Thanh tien: " + tinhThanhTien();
        }
    }

    // ===== Chuc nang =====
    static void nhapDanhSach() {
        int n = (int) nhapSo("Nhap so luong sach: ");
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Sach thu " + i + " ---");
            Sach s = nhapChuoi("1. Sach giao khoa  2. Sach tham khao: ").equals("1")
                    ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhap();
            ds.add(s);
        }
    }

    static void tongTungLoai() {
        double gk = 0, tk = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) gk += s.tinhThanhTien();
            else tk += s.tinhThanhTien();
        }
        System.out.println("Tong SGK: " + gk + "\nTong STK: " + tk);
    }

    static void trungBinhGiaSTK() {
        double tong = 0; int dem = 0;
        for (Sach s : ds)
            if (s instanceof SachThamKhao) { tong += s.donGia; dem++; }
        System.out.println(dem == 0 ? "Khong co sach tham khao!" : "TB don gia STK: " + tong / dem);
    }

    static void sgkCuaNXB() {
        String nxb = nhapChuoi("Nhap NXB: ");
        boolean co = false;
        for (Sach s : ds)
            if (s instanceof SachGiaoKhoa && s.nhaXuatBan.equalsIgnoreCase(nxb)) { System.out.println(s); co = true; }
        if (!co) System.out.println("Khong co SGK cua NXB " + nxb);
    }

    // ===== Yeu cau 3 =====
    static void tongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) tong += s.tinhThanhTien();   // da hinh
        System.out.println("Tong tien tat ca sach: " + tong);
    }

    public static void main(String[] args) {
        String chon;
        do {
            chon = nhapChuoi("\n===== QUAN LY SACH THU VIEN =====\n"
                    + "1. Nhap danh sach\n2. Xuat danh sach\n3. Tong thanh tien tung loai\n"
                    + "4. TB don gia sach tham khao\n5. SGK cua NXB X\n6. Tong tien tat ca sach\n0. Thoat\nChon: ");
            switch (chon) {
                case "1": nhapDanhSach(); break;
                case "2": if (ds.isEmpty()) System.out.println("Danh sach rong!"); else ds.forEach(System.out::println); break;
                case "3": tongTungLoai(); break;
                case "4": trungBinhGiaSTK(); break;
                case "5": sgkCuaNXB(); break;
                case "6": tongTienTatCa(); break;
            }
        } while (!chon.equals("0"));
    }
}