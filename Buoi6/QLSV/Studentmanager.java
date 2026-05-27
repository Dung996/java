package Buoi6.QLSV;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Studentmanager {
    
    // Phương thức đọc dữ liệu từ file và tạo mảng Student
    public static void main(String[] args) {
        // Khai báo mảng Student lưu trữ danh sách sinh viên
        Student[] originalList = null;
        String fileName = "Buoi6/QLSV/Student.txt"; // Tên file chứa dữ liệu sinh viên
        String outputFile = "Buoi6/QLSV/output_students.txt";
        originalList = readfile(originalList, fileName);
        Student[] backupList = getBackupList(originalList);
        extracted(backupList, outputFile);
    }

    private static Student[] readfile(Student[] originalList, String fileName) {
        try {
            // Tạo đối tượng FileReader để mở file Student.txt
            FileReader fileReader = new FileReader(fileName);
            
            // Tạo BufferedReader để đọc file hiệu quả
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            
            // Đọc dòng đầu tiên từ file
            String firstLine = bufferedReader.readLine();
            
            // Chuyển đổi dòng đầu tiên từ chuỗi String sang số nguyên (số lượng sinh viên)
            int numberOfStudents = Integer.parseInt(firstLine);
            
            // Khởi tạo mảng originalList với kích thước bằng số lượng sinh viên
            originalList = new Student[numberOfStudents];
            
            // Vòng lặp để đọc và xử lý dữ liệu của từng sinh viên
            for (int i = 0; i < numberOfStudents; i++) {
                
                // Đọc dòng tiếp theo từ file chứa thông tin một sinh viên
                String line = bufferedReader.readLine();
                
                // Tách dữ liệu bằng dấu phẩy (,) thành mảng data
                String[] data = line.split(",");
                
                // Lấy ID từ phần tử đầu tiên của mảng data
                String id = data[0];
                
                // Lấy tên sinh viên từ phần tử thứ hai của mảng data
                String fullname = data[1];
                
                // Lấy điểm GPA từ phần tử thứ ba, chuyển đổi từ String sang double
                double gpa = Double.parseDouble(data[2]);
                
                // Tạo đối tượng Student mới với các thông tin đã lấy
                Student student = new Student(id, fullname, gpa);
                
                // Thêm đối tượng Student vào mảng originalList tại vị trí i
                originalList[i] = student;
                
                // In ra thông tin sinh viên vừa đọc được
                System.out.println("Đã thêm: " + student);
            }
            
            // Đóng BufferedReader sau khi đọc xong
            bufferedReader.close();
            
            // Đóng FileReader sau khi đọc xong
            fileReader.close();
            
            // In ra danh sách toàn bộ sinh viên
            System.out.println("\n=== Danh sách sinh viên ===");
            for (Student student : originalList) {
                System.out.println(student);
            }
            
        } catch (IOException e) {
            // Bắt lỗi nếu file không tồn tại hoặc lỗi đọc file
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
        return originalList;
    }

    private static void extracted(Student[] backupList, String outputFile) {
        System.out.println("\n=== Danh sách sinh viên sau khi sắp xếp theo fullname ===");
        for (Student student : backupList) {
            System.out.println(student);
        }
        
        // Ghi dữ liệu ra file
        try {
            // Tạo đối tượng FileWriter để ghi dữ liệu vào file
            FileWriter fw = new FileWriter(outputFile);
            
            // Tạo BufferedWriter để ghi file hiệu quả
            BufferedWriter bw = new BufferedWriter(fw);
            
            // Ghi số lượng sinh viên lên dòng đầu tiên
            bw.write(backupList.length + "");
            bw.newLine();
            
            // Vòng lặp để ghi thông tin từng sinh viên
            for (int i = 0; i < backupList.length; i++) {
                // Ghép các thông tin với dấu phẩy giữa chúng
                String line = backupList[i].getID() + "," + backupList[i].getfullname() + "," + backupList[i].getGPA();
                
                // Ghi dòng thông tin vào file
                bw.write(line);
                
                // Xuống dòng mới (trừ dòng cuối cùng)
                if (i < backupList.length - 1) {
                    bw.newLine();
                }
            }
            
            // Đóng BufferedWriter để lưu file
            bw.close();
            
            // Đóng FileWriter
            fw.close();
            
            // In thông báo thành công
            System.out.println("\n✓ Dữ liệu đã được ghi vào file " + outputFile);
            
        } catch (IOException e) {
            // Bắt lỗi nếu không thể ghi file
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    private static Student[] getBackupList(Student[] originalList) {
        // Tạo mảng backupList có cùng kích thước với originalList
        Student[] backupList = new Student[originalList.length];
        
        // Vòng lặp sao chép từng phần tử từ originalList sang backupList
        for(int i = 0; i < originalList.length; i++){
            backupList[i] = originalList[i];
        }
        
        // Sắp xếp mảng backupList theo fullName tăng dần (Bubble Sort)
        for(int i = 0; i < backupList.length - 1; i++){
            for(int j = 0; j < backupList.length - 1 - i; j++){
                // So sánh fullName của hai phần tử liền kề
                if(backupList[j].getfullname().compareTo(backupList[j + 1].getfullname()) > 0){
                    // Hoán đổi hai phần tử nếu fullName phía trước lớn hơn phía sau
                    Student temp = backupList[j];
                    backupList[j] = backupList[j + 1];
                    backupList[j + 1] = temp;
                }
            }   
        }
        return backupList;
    }
}
