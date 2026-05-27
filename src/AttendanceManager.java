import java.util.ArrayList;
import java.util.List;

public class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> studentList;

    public AttendanceManager() {
        this.studentList = new ArrayList<>();
    }

    public List<Student> getStudentList() {
        return this.studentList;
    }

    @Override
    public void add(Student item) {
        studentList.add(item);
    }

    @Override
    public void delete(int index) {
        if(index >= 0 && index < studentList.size()) {
            studentList.remove(index);
        }else{
            System.err.println("Vi tri index khong ton tai");
        }
    }

    @Override
    public void update(int index, Student item) {
        if(index >= 0 && index < studentList.size()) {
            studentList.set(index, item);
        }else{
            System.err.println("Vi tri index khong ton tai");
        }
    }

    @Override
    public void display() {
        if(studentList.isEmpty()) {
            System.out.println("Danh sach sinh vien trong");
        }else{
            System.out.println("Danh sach sinh vien:");
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println((i + 1) + ". " + studentList.get(i).toString());
            }
        }
    }
}
