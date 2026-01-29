import java.util.Scanner;

public class MSSVManager {
    static final int MAX = 100;
    static String[] mssvList = new String[MAX];
    static int size = 0;
    static Scanner sc = new Scanner(System.in);
    static final String REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> showList();
                case 2 -> addMSSV();
                case 3 -> updateMSSV();
                case 4 -> deleteMSSV();
                case 5 -> searchMSSV();
                case 6 -> System.out.println("Thoat chuong trinh.Hen gap lai !");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 6);
    }

    static void showMenu() {
        System.out.println("\n===== QUAN LY MA SO SINH VIEN =====");
        System.out.println("1. Hien thi");
        System.out.println("2. Them moi");
        System.out.println("3. Cap nhat");
        System.out.println("4. Xoa");
        System.out.println("5. Tim kiem");
        System.out.println("6. Thoat");
        System.out.print("Chon: ");
    }

    static void showList() {
        if (size == 0) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }

    static void addMSSV() {
        if (size == MAX) {
            System.out.println("Danh sach da day!");
            return;
        }

        String id;
        do {
            System.out.print("Nhap MSSV (Bxxxxxxx): ");
            id = sc.nextLine().trim();

            if (!id.matches(REGEX)) {
                System.out.println("Sai dinh dang! VD: B2101234");
            }

        } while (!id.matches(REGEX));

        mssvList[size++] = id;
        System.out.println("Them thanh cong!");
    }

    static void updateMSSV() {
        showList();
        if (size == 0)
            return;

        System.out.print("Nhap vi tri can sua: ");
        int index = Integer.parseInt(sc.nextLine()) - 1;

        if (index < 0 || index >= size) {
            System.out.println("Index khong hop le!");
            return;
        }

        String id;
        do {
            System.out.print("Nhap MSSV moi: ");
            id = sc.nextLine().trim();

            if (!id.matches(REGEX)) {
                System.out.println("Sai dinh dang! VD: B2101234");
            }

        } while (!id.matches(REGEX));

        mssvList[index] = id;
        System.out.println("Cap nhat thanh cong!");
    }

    static void deleteMSSV() {
        System.out.print("Nhap MSSV can xoa: ");
        String key = sc.nextLine().trim();

        for (int i = 0; i < size; i++) {
            if (mssvList[i].equalsIgnoreCase(key)) {
                for (int j = i; j < size - 1; j++) {
                    mssvList[j] = mssvList[j + 1];
                }
                size--;
                System.out.println("Da xoa!");
                return;
            }
        }
        System.out.println("Khong tim thay MSSV!");
    }

    static void searchMSSV() {
        System.out.print("Nhap chuoi tim kiem: ");
        String key = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (mssvList[i].toLowerCase().contains(key)) {
                System.out.println(mssvList[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong co ket qua!");
        }
    }
}
