package service;

import dao.StudentDao;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import model.Student;

public class StudentService {
	private final StudentDao studentDao;

	public StudentService(StudentDao studentDao) {
		this.studentDao = studentDao;
	}

	public void addStudent(Student student) {
		validateStudent(student);
		try {
			boolean inserted = studentDao.insert(student);
			if (!inserted) {
				throw new IllegalStateException("Failed to insert student record.");
			}
		} catch (SQLException e) {
			throw mapSqlException(e);
		}
	}

	public List<Student> getAllStudents() {
		try {
			return studentDao.findALL();
		} catch (SQLException e) {
			throw new IllegalStateException("Unable to load students: " + e.getMessage(), e);
		}
	}

	public Optional<Student> findByCode(String studentCode) {
		if (studentCode == null || studentCode.trim().isEmpty()) {
			throw new IllegalArgumentException("Student code is required.");
		}
		try {
			return studentDao.findByCode(studentCode.trim());
		} catch (SQLException e) {
			throw new IllegalStateException("Unable to search student: " + e.getMessage(), e);
		}
	}

	public void updateStudent(Student student) {
		validateStudent(student);
		try {
			boolean updated = studentDao.update(student);
			if (!updated) {
				throw new IllegalArgumentException("No student found with code: " + student.getStudent_code());
			}
		} catch (SQLException e) {
			throw mapSqlException(e);
		}
	}

	public void deleteByCode(String studentCode) {
		if (studentCode == null || studentCode.trim().isEmpty()) {
			throw new IllegalArgumentException("Student code is required.");
		}
		try {
			boolean deleted = studentDao.deleteByCode(studentCode.trim());
			if (!deleted) {
				throw new IllegalArgumentException("No student found with code: " + studentCode);
			}
		} catch (SQLException e) {
			throw new IllegalStateException("Database error during delete: " + e.getMessage(), e);
		}
	}

	private void validateStudent(Student student) {
		if (student == null) {
			throw new IllegalArgumentException("Student object cannot be null.");
		}
		if (student.getStudent_code() == null || student.getStudent_code().trim().isEmpty()) {
			throw new IllegalArgumentException("Student code is required.");
		}
		if (student.getFull_name() == null || student.getFull_name().trim().isEmpty()) {
			throw new IllegalArgumentException("Full name is required.");
		}
		String email = student.getEmail();
		if (email == null || !email.contains("@") || !email.contains(".")) {
			throw new IllegalArgumentException("Valid email is required.");
		}
		if (Double.parseDouble(student.getGpa()) < 0.0 || Double.parseDouble(student.getGpa()) > 4.0) {
			throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
		}
	}

	private RuntimeException mapSqlException(SQLException e) {
		if ("23505".equals(e.getSQLState())) {
			return new IllegalArgumentException("Duplicate student code or email.");
		}
		if ("23514".equals(e.getSQLState())) {
			return new IllegalArgumentException("Value violates database check constraint.");
		}
		return new IllegalStateException("Database error: " + e.getMessage(), e);
	}
}