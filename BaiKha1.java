package BaiTapVeNhaSession7;
import java.util.Date;

public class Student {
    // Attributes (private)
    private String studentId;
    private String fullName;
    private Date dateOfBirth;
    private String email;
    private String phoneNumber;

    // Constructor
    public Student(String studentId, String fullName, Date dateOfBirth, String email, String phoneNumber) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    // Getter & Setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Methods
    public void registerCourse(String courseName) {
        System.out.println(fullName + " registered for course: " + courseName);
    }

    public void viewGrades() {
        System.out.println("Displaying grades for " + fullName);
    }

    public void updateInfo(String email, String phoneNumber) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        System.out.println("Information updated successfully!");
    }
}
