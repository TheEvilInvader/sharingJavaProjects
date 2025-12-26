package CRUD;

public interface DatabaseOperation {
	void createStudent(Student student);

	void selectStudentById(int studentId);

	void readAllStudents();

	void update(Student student, int studentId);

	void delete(int studentId);

}
