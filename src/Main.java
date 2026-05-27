import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();

        while (true) {
            System.out.println("\n**************** MENU QUẢN LÝ ĐIỂM DANH ****************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Nhập ID sinh viên: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        String name;
                        while (true) {
                            System.out.print("Nhập tên sinh viên: ");
                            name = scanner.nextLine().trim();
                            if (name.isEmpty()) {
                                System.err.println("Vui lòng ko để trống !");
                            } else break;
                        }
                        manager.add(new Student(id, name));
                        System.out.println("Thêm sinh viên thành công.");
                        break;

                    case 2:
                        // In danh sách ra trước theo đúng như ảnh chụp
                        manager.display();

                        System.out.print("Nhập id sinh viên cần sửa:\n");
                        int updateId = Integer.parseInt(scanner.nextLine());

                        int foundIndexUpdate = -1;
                        List<Student> listForUpdate = manager.getStudentList();

                        // Dò tìm vị trí (Index) dựa trên ID
                        for (int i = 0; i < listForUpdate.size(); i++) {
                            if (listForUpdate.get(i).getId() == updateId) {
                                foundIndexUpdate = i;
                                break;
                            }
                        }

                        if (foundIndexUpdate != -1) {
                            System.out.print("Nhập tên mới sinh viên:\n");
                            String newName = scanner.nextLine().trim();

                            // Gọi hàm update với index đã tìm được
                            manager.update(foundIndexUpdate, new Student(updateId, newName));
                            System.out.println("Sinh viên đã được sửa thành công.");
                        } else {
                            System.err.println("Không tìm thấy sinh viên có ID: " + updateId);
                        }
                        break;

                    case 3:
                        manager.display();

                        System.out.print("Nhập id sinh viên cần xóa:\n");
                        int deleteId = Integer.parseInt(scanner.nextLine());

                        int foundIndexDelete = -1;
                        List<Student> listForDelete = manager.getStudentList();

                        for (int i = 0; i < listForDelete.size(); i++) {
                            if (listForDelete.get(i).getId() == deleteId) {
                                foundIndexDelete = i;
                                break;
                            }
                        }

                        if (foundIndexDelete != -1) {
                            manager.delete(foundIndexDelete);
                            System.out.println("Đã xóa thành công sinh viên !");
                        } else {
                            System.err.println("Không tìm thấy sinh viên có ID: " + deleteId);
                        }
                        break;

                    case 4:
                        manager.display();
                        break;

                    case 5:
                        System.exit(0);

                    default:
                        System.err.println("Lựa chọn không hợp lệ!");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập số hợp lệ!");
            }
        }
    }
}