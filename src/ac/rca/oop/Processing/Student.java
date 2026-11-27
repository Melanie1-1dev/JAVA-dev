package ac.rca.oop.Processing;

import java.time.LocalDate;

public class Student {
    private String code;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dob;
    private String school;

    public Student(String code, String firstName, String lastName, String email, LocalDate dob, String school) {
        this.code = code;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.dob = dob;
        this.school = school;
    }

    public String getCode() { return code; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public LocalDate getDob() { return dob; }
    public String getSchool() { return school; }
}
