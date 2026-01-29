import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] studentIDs = new String[100]; // khai báo mảng ban đầu
        int n = 5;
        // thêm dữ liệu vào mảng
        for (int i = 0; i < n; i++) {
            studentIDs[i] = "B" + (i + 1) + "012345";
        }

        int choice;
        String regexId = "^B\\d{7}$"; // regex kiểm tra id

        do {
            // in menu
            System.out.println("""
                    ---------- MENU QUẢN LÝ MSSV ----------
                    1. Hiển thị danh sách MSSV
                    2. Thêm mới MSSV
                    3. Cập nhật MSSV theo vị trí
                    4. Xóa MSSV
                    5. Tìm kiếm MSSV
                    6. Thoát
                    --------------------------------------
                    """);
            System.out.print("--> Lựa chọn: ");
            choice = input.nextInt();
            input.nextLine(); //xóa dấu enter

            switch (choice) {
                case 1: {
                    if (n == 0) { // kiểm tra mảng, rỗng thì không in
                        System.out.println("Danh sách rỗng!");
                    } else {
                        // in danh sách
                        System.out.println("Danh sách MSSV:");
                        for (int i = 0; i < n; i++) {
                            System.out.println((i + 1) + ". " + studentIDs[i]);
                        }
                    }
                    break;
                }

                case 2: {
                    if (n == 100) { // kiểm tra maảng đầy thì không thêm
                        System.out.println("Mảng đã đầy, không thể thêm!");
                        break;
                    }

                    String newId;
                    // nhập vfa kiểm tra id
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        newId = input.nextLine();
                        if (!newId.matches(regexId)) {
                            System.out.println("Sai định dạng!");
                        }
                    } while (!newId.matches(regexId));

                    studentIDs[n] = newId; // thêm vào cuối mảng
                    n++;
                    System.out.println("Thêm MSSV thành công!");
                    break;
                }

                case 3: {
                    System.out.printf("Nhập vị trí cần sửa (1 - %d): ", n);
                    int index = input.nextInt();
                    input.nextLine();

                    if (index < 1 || index > n) { // kiểm tra vị trí có trong mảng không
                        System.out.println("Vị trí không hợp lệ!");
                        break;
                    }

                    String newId;
                    do {
                        System.out.print("Nhập MSSV mới: ");
                        newId = input.nextLine();
                        if (!newId.matches(regexId)) {
                            System.out.println("Sai định dạng MSSV!");
                        }
                    } while (!newId.matches(regexId));

                    // cập nhật
                    studentIDs[index - 1] = newId;
                    System.out.println("Cập nhật thành công!");
                    break;
                }
                case 4: {
                    System.out.print("Nhập MSSV cần xóa: ");
                    String deleteId = input.nextLine();

                    // kiểm tra vj trí có trong mảng không
                    int pos = -1;
                    for (int i = 0; i < n; i++) {
                        if (studentIDs[i].equalsIgnoreCase(deleteId)) {
                            pos = i;
                            break;
                        }
                    }

                    if (pos == -1) {
                        System.out.println("Không tìm thấy MSSV!");
                    } else {
                        for (int i = pos; i < n - 1; i++) {
                            studentIDs[i] = studentIDs[i + 1];
                        }
                        studentIDs[n - 1] = null;
                        n--;
                        System.out.println("Xóa MSSV thành công!");
                    }
                    break;
                }

                case 5: {
                    System.out.print("Nhập chuỗi cần tìm: ");
                    String keyword = input.nextLine().toLowerCase();

                    boolean found = false;
                    System.out.println("Kết quả tìm kiếm:");
                    for (int i = 0; i < n; i++) {
                        // tìm id có chứa chuỗi nhập vào
                        if (studentIDs[i].toLowerCase().contains(keyword)) {
                            System.out.println((i + 1) + ". " + studentIDs[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không có MSSV phù hợp!");
                    }
                    break;
                }

                case 6: {
                    System.out.println("Thoát chương trình!");
                    break;
                }
                default: {
                    System.out.println("Lựa chọn không hợp lệ!");
                }
            }

        } while (choice != 6);
    }
}
