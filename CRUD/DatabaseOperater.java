package CRUD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseOperater implements DatabaseOperation{
	@Override
	public void createStudent(Student student) {
		String sql = "INSERT INTO students (name, age, id) VALUES (?, ?, ?)";

        try (Connection conn = CreateConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
				stmt.setString(1, student.getName());
				stmt.setInt(2, student.getAge());
				stmt.setInt(3, student.getId());
				stmt.executeUpdate();
				System.out.println("Student Created Successfully");
			} catch (Exception e) {
				e.printStackTrace();
			}
	}
	@Override
	public void selectStudentById(int studentId) {
		String sql = "SELECT * FROM Students WHERE id = ?";
		try (Connection conn = CreateConnection.getConnection();
			PreparedStatement stmt = conn.prepareStatement(sql)) {
				stmt.setInt(1, studentId);
				ResultSet rs = stmt.executeQuery();
				while (rs.next()) {
					System.out.println("ID: " + rs.getInt("id"));
					System.out.println("Name: " + rs.getString("name"));
					System.out.println("Age: " + rs.getInt("age"));
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
	}
	@Override
	public void readAllStudents() {
        String sql = "SELECT * FROM students";

        try (Connection conn = CreateConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
				System.out.println("Name: " + rs.getString("name"));
				System.out.println("Age: " + rs.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	@Override
	public void update(String studentName, int studentAge, int studentId) {
		String sql = "UPDATE students SET name = ?, age = ? WHERE id = ?";

		try (Connection conn = CreateConnection.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setString(1, studentName);
			stmt.setInt(2, studentAge);
			stmt.setInt(3, studentId);

			int rowsAffected = stmt.executeUpdate();
			if (rowsAffected > 0) {
				System.out.println("Student updated successfully.");
			} else {
				System.out.println("No student found with the given ID.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void delete(int studentId) {
		String sql = "DELETE FROM students WHERE id = ?";

		try (Connection conn = CreateConnection.getConnection();
			 PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, studentId);
			int rowsAffected = stmt.executeUpdate();

			if (rowsAffected > 0) {
				System.out.println("Student deleted successfully.");
			} else {
				System.out.println("No student found with the given ID.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
