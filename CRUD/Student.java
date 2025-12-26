package CRUD;

public class Student {
	private String name;
	private int age;
	private int id;
	public Student(String studentName, int studentAge, int studentId) {
		this.name = studentName;
		this.age = studentAge;
		this.id = studentId;
	}

	public String getName() { return name; }
    public int getAge() { return age; }
    public int getId() { return id; }

	public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
}

