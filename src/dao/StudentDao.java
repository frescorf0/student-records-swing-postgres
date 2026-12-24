package dao;
import db.DatabaseConnection;
import java.sql.*;
import java.util.*;
import model.Student;
public class StudentDao {
	private final DatabaseConnection databaseConnection;
	
	public StudentDao(DatabaseConnection databaseConnection) {
		this.databaseConnection= databaseConnection;
	}
	
	public boolean insert(Student student) throws SQLException{
		String sql ="INSERT INTO students(student_code, full_name, email, gpa) VALUES(?,?,?,?)";
		try(Connection conn = databaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)){
			ps.setString(1, student.getStudent_code());
			ps.setString(2, student.getFull_name());
			ps.setString(3, student.getEmail());
			ps.setDouble(4, Double.parseDouble(student.getGpa().trim()));
			return ps.executeUpdate() > 0;
		}
		
	}
	public List<Student> findALL() throws SQLException{
		String sql = "SELECT id,student_code,full_name,email,gpa,created_at FROM students order by id";
		List<Student> students = new ArrayList<>();
		try(Connection conn = databaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				students.add(mapRow(rs));
			}
		}
		return students;
	}
	
	public boolean update(Student student) throws SQLException {
		String sql = "UPDATE students SET full_name = ?, email = ?, gpa = ? WHERE student_code = ?";
		try (Connection conn = databaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, student.getFull_name());
			ps.setString(2, student.getEmail());
			ps.setDouble(3, Double.parseDouble(student.getGpa()));
			ps.setString(4, student.getStudent_code());
			return ps.executeUpdate() > 0;
		}
	}

	public boolean deleteByCode(String studentCode) throws SQLException {
		String sql = "DELETE FROM students WHERE student_code = ?";
		try (Connection conn = databaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, studentCode);
			return ps.executeUpdate() > 0;
		}
	}

	private Student mapRow(ResultSet rs) throws SQLException {
		Student student = new Student();
		student.setId(rs.getInt("id"));
		student.setStudent_code(rs.getString("student_code"));
		student.setFull_name(rs.getString("full_name"));
		student.setEmail(rs.getString("email"));
		student.setGpa(rs.getDouble("gpa"));
		Timestamp ts = rs.getTimestamp("created_at");
		student.setCreated_at(ts != null ? ts.toLocalDateTime() : null);
		return student;
	}
	
	public Optional<Student> findByCode(String studentCode) throws SQLException {
		String sql = "SELECT id, student_code, full_name, email, gpa, created_at FROM students WHERE student_code = ?";
		try (Connection conn = databaseConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, studentCode);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return Optional.of(mapRow(rs));
				}
			}
		}
		return Optional.empty();
	}
	
}
