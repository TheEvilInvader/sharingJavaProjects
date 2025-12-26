package CRUD;

public interface DatabaseOperation {
	void createStudent(Student student);

	void selectStudentById(int studentId);

	void readAllStudents();

	void update(String studentName, int studentAge, int studentId);

	void delete(int studentId);

}
