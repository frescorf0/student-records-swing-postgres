package model;
import java.time.*;
import java.util.Objects;
public class Student {
	private int id;
	private double gpa;
	private String student_code,full_name,email;
	private LocalDateTime created_at;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getGpa() {
		return Double.toString(gpa);
	}
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	public String getStudent_code() {
		return student_code;
	}
	public void setStudent_code(String student_code) {
		this.student_code = student_code;
	}
	public String getFull_name() {
		return full_name;
	}
	public void setFull_name(String full_name) {
		this.full_name = full_name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public LocalDateTime getCreated_at() {
		return created_at;
	}
	public void setCreated_at(LocalDateTime time) {
		this.created_at = time;
	}
	public Student(int id, double gpa, String student_code, String full_name, String email, LocalDateTime created_at) {
		this.id = id;
		this.gpa = gpa;
		this.student_code = student_code;
		this.full_name = full_name;
		this.email = email;
		this.created_at = created_at;
	}
	public Student() {
	}
	public Student(double gpa, String student_code, String full_name, String email) {
		this.gpa = gpa;
		this.student_code = student_code;
		this.full_name = full_name;
		this.email = email;
	}
	@Override
	public int hashCode() {
		return Objects.hash(student_code);
	}
	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if(!(o instanceof Student)) return false;
		Student student = (Student) o;
		return Objects.equals(student_code, student.student_code);
	}
	@Override
	public String toString() {
		return id + " | " + student_code + " | " + full_name + " | " + email + " | GPA: " + gpa;
	}
}
