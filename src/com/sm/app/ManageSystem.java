package com.sm.app;
import java.util.*;
import java.io.*;
public class ManageSystem {
	
	/* Add
	 * Remove
	 * View all
	 * Search
	 * Update
	 * Save
	 * Exit
	 */
	static ArrayList<Student> students = new ArrayList<>();
	static Scanner in = new Scanner(System.in);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f = new File("student.txt");
		if(f.exists() == false) {
			return;
		}
		
		try(Scanner file = new Scanner(f)){
			while (file.hasNextLine()) {
				String[] data = file.nextLine().split(",");
				double gpa = Double.parseDouble(data[3]); 
				Student st = new Student(data[0], data[1], data[2], gpa);
				students.add(st);
			}
		}catch (Exception e) {
			System.out.println("Load Error");
			return;
		}
		
		while(true) {
			showMenu();
			int menu = in.nextInt();
			in.nextLine();
			
			switch(menu) {
				case 1 :
					addStudent();
					break;
				case 2:
					removeStudent();
					break;
				case 3:
					viewStudent();
					break;
				case 4 :
					searchStudent();
					break;
				case 5:
					updateStudent();
					break;
				case 6:
					saveStudent();
					break;
				case 7 :
					saveStudent();
					System.out.println("Exit Program");
					return;
				default:
					System.out.println("Invalid Input");
			}
		}
	}
	
	public static void showMenu() {
		System.out.println("\n---- Student Management ----");
		System.out.println("1. Add Student");
		System.out.println("2. Remove Student");
		System.out.println("3. View All Student");
		System.out.println("4. Search Student");
		System.out.println("5. Update Student");
		System.out.println("6. Save Student");
		System.out.println("7. Exit Program");
		System.out.println("Enter(1-7): ");
	}
	
	public static void addStudent() {
		System.out.println("Enter ID: ");
		String id = in.nextLine();
		System.out.println("Enter name: ");
		String name = in.nextLine();
		System.out.println("Enter major: ");
		String major = in.nextLine();
		System.out.println("Enter GPA: ");
		double gpa = in.nextDouble();
		in.nextLine();
		
		Student st = new Student(id, name, major, gpa);
		students.add(st);
		System.out.println("Student Added");
	}
	
	public static void removeStudent() {
		System.out.println("Enter ID: ");
		String id = in.nextLine();
		
		Iterator<Student> it = students.iterator();
		while(it.hasNext()){
			if(it.next().getId().equals(id)) {
				it.remove();
				System.out.println("Student Removed");
				return;
			}
		}
		System.out.println("Student Not Found");
	}
	
	public static void viewStudent() {
		if(students.isEmpty()) {
			System.out.println("There are no student.");
			return;
		}
		
		for(Student s:students) {
			System.out.println(s.toString());
		}
	}
	
	public static void searchStudent() {
		System.out.println("Enter ID: ");
		String id = in.nextLine();
		
		for(Student s:students) {
			if(s.getId().equals(id)) {
				System.out.println(s.toString());
				return;
			}
		}
		System.out.println("Student Not Found");
	}
	
	public static void updateStudent() {
		System.out.println("Enter ID: ");
		String id= in.nextLine();
		
		for(Student s:students) {
			if(s.getId().equals(id)) {
				System.out.println("New name: ");
				s.setName(in.nextLine());
				System.out.println("New major: ");
				s.setMajor(in.nextLine());
				System.out.println("New GPA: ");
				s.setGpa(in.nextDouble());
				
				System.out.println("Student Updated");
				System.out.println(s.toString());
				return;
			}
		}
		
		System.out.println("Student Not Found");
	}
	
	public static void saveStudent() {
		try(PrintWriter pw = new PrintWriter("student.txt")){
			for(Student s:students) {
				pw.println(s.getId()+","+s.getName()+","+s.getMajor()+","+s.getGpa());
			}
			System.out.println("File Saved");
		}catch(Exception e) {
			System.out.println("Error Saving File");
		}
	}

}
