package Sample.FirstHibernate;

import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity  //tells hibernate that this is the "entity we use now
@Table(name = "student")   //tells hibernate that this is the "table" explicitly mention the table name if it is different from class name
public class Student {
	@Id //tells hibernate that this is the "primary key in the table"
	@GeneratedValue(strategy = GenerationType.IDENTITY) //tells hibernate that this is the "auto increment "used in the table
	int id;
	@Column  //tells hibernate that this is the "normal columns present in table"
	String name;
	@Column
	int marks;
	@Column
	String email;
	public Student(int id, String name, int marks, String email) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.email = email;
	}
//	one more constructor without id, bcz id is set as auto-increment
	public Student(String name, int marks, String email) {
		super();
		this.name = name;
		this.marks = marks;
		this.email = email;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", email=" + email + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(email, id, marks, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(email, other.email) && id == other.id && marks == other.marks
				&& Objects.equals(name, other.name);
	}
	
}
