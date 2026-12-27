package Exp3_ZengHongzhi;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// 学生类
class Student {
    private String name;
    private String classname;
    private String id;

    public Student(String name, String classname, String id) {
        this.name = name;
        this.classname = classname;
        this.id = id;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClassname() {
        return classname;
    }

    public void setClassname(String classname) {
        this.classname = classname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "姓名：" + name + ", 班级：" + classname + ", 学号：" + id;
    }
}

public class Exp31_StudentDataStorage_ZengHongzhi {
	// 将学生信息写入文件
    public static void writeStudentsToFile(List<Student> students, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Student student : students) {
                writer.write(student.getName() + "," + student.getClassname() + "," + student.getId());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 从文件中读取学生信息
    public static List<Student> readStudentsFromFile(String filePath) {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                students.add(new Student(parts[0], parts[1], parts[2]));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return students;
    }

    public static void main(String[] args) {
        // 创建学生对象
        List<Student> students = new ArrayList<>();
        students.add(new Student("张三", "计算机科学与技术1班", "3122010001"));
        students.add(new Student("李四", "计算机科学与技术2班", "3122010002"));
        students.add(new Student("王五", "计算机科学与技术3班", "3122010003"));

        // 将学生信息写入文件
        String filePath = "students.txt";
        writeStudentsToFile(students, filePath);

        // 从文件中读取学生信息
        List<Student> loadedStudents = readStudentsFromFile(filePath);

        // 展示学生信息
        for (Student student : loadedStudents) {
            System.out.println(student);
        }
    }
}
