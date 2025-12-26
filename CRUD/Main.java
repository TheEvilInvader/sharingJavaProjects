package CRUD;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int studentId;
		int	studentAge;
		String studentName;
		Student newStudent;
		System.out.println("Welcome to the Student Management System");
		System.out.println("Please select a number for the operation you want");
		System.out.println("1. Create Student");
		System.out.println("2. Read Student by ID");
		System.out.println("3. Read All Students");
		System.out.println("4. Update Student");
		System.out.println("5. Delete Student");
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		DatabaseOperater dbOperater = new DatabaseOperater();
		Student student = new Student("Hi", 20, 1);
		dbOperater.createStudent(student);

		switch (choice) {
			case 1:
				{
					System.out.println("give the student a name, age , id");
					studentName = scanner.next();
					studentAge = scanner.nextInt();
					studentId = scanner.nextInt();
					newStudent = new Student(studentName, studentAge, studentId);
					dbOperater.createStudent(newStudent);
					break;
				}
			case 2:
				{
					System.out.println("Enter Student ID to read:");
					studentId = scanner.nextInt();
					dbOperater.selectStudentById(studentId);
					break;
				}
			case 3:
				{
					dbOperater.readAllStudents();
					break;
				}
			case 4:
				{
					System.out.println("Enter Student ID to update and the new name and age");
					studentName = scanner.next();
					studentAge = scanner.nextInt();
					studentId = scanner.nextInt();
					dbOperater.update(studentName, studentAge, studentId);
					break;
				}
			case 5:
				{
					System.out.println("Enter Student ID to delete:");
					studentId = scanner.nextInt();
					dbOperater.delete(studentId);
					break;
				}
		}
		scanner.close();
	}
}
