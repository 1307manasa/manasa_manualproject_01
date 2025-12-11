package CoreJavaProject1;

//public class EduSmart {

//}

//package CoreJavaProject1;

//================= INTERFACE =================
interface ProgressTrackable {
 void trackProgress();
}

//================= ABSTRACT USER CLASS =================
abstract class User {
 private String name;
 private String email;
 private int userId;

 public User(String name, String email, int userId) {
     this.name = name;
     this.email = email;
     this.userId = userId;
 }

 public String getName() { return name; }
 public String getEmail() { return email; }
 public int getUserId() { return userId; }

 public abstract void viewProfile();

 public final void displayWelcome() {
     System.out.println("Welcome, " + name + "!");
 }
}

//================= STUDENT CLASS =================
class Student extends User implements ProgressTrackable {
 private String course1;
 private String course2;

 public Student(String name, String email, int userId) {
     super(name, email, userId);
 }

 // Enroll course (simple logic)
 public void enrollCourse(String course) {
     if (course1 == null) {
         course1 = course;
     } else if (course2 == null) {
         course2 = course;
     } else {
         System.out.println("Max courses reached for " + getName());
     }
 }

 @Override
 public void viewProfile() {
     displayWelcome();
     System.out.println("Student ID: " + getUserId());
     System.out.println("Email: " + getEmail());
     System.out.println("Enrolled: " + course1 + ", " + course2);
     System.out.println();
 }

 @Override
 public void trackProgress() {
     System.out.println(getName() + " is learning well!");
 }
}

//================= INSTRUCTOR CLASS =================
class Instructor extends User {
 private String created1;
 private String created2;

 public Instructor(String name, String email, int userId) {
     super(name, email, userId);
 }

 public void createCourse(String course) {
     if (created1 == null) created1 = course;
     else if (created2 == null) created2 = course;
     else System.out.println("Max courses created!");
 }

 @Override
 public void viewProfile() {
     displayWelcome();
     System.out.println("Instructor ID: " + getUserId());
     System.out.println("Courses Created: " + created1 + ", " + created2);
     System.out.println();
 }
}

//================= ADMIN CLASS =================
class Admin extends User {
 public Admin(String name, String email, int userId) {
     super(name, email, userId);
 }

 public void removeUser(User user) {
     System.out.println("Removed user: " + user.getName());
 }

 @Override
 public void viewProfile() {
     displayWelcome();
     System.out.println("Admin Email: " + getEmail());
     System.out.println();
 }
}

//================= COURSE CLASS =================
class Course {
 private String title;
 private int hours;
 private final int maxStudents;

 public Course(String title, int hours, int maxStudents) {
     this.title = title;
     this.hours = hours;
     this.maxStudents = maxStudents;
 }

 // Simple constructor overloading
 public Course(String title) {
     this(title, 10, 50);
 }

 public void showDetails() {
     System.out.println("Course: " + title);
     System.out.println("Hours: " + hours);
     System.out.println("Max Students: " + maxStudents);
     System.out.println();
 }
}

//================= MAIN CLASS =================
public class EduSmart {
 public static void main(String[] args) {

     // Create students
     Student s1 = new Student("John", "john@mail.com", 101);
     Student s2 = new Student("Sara", "sara@mail.com", 102);

     // Create instructors
     Instructor i1 = new Instructor("Ravi", "ravi@mail.com", 201);
     Instructor i2 = new Instructor("Kiran", "kiran@mail.com", 202);

     // Admin
     Admin admin = new Admin("Admin", "admin@mail.com", 1);

     // Instructors create courses
     i1.createCourse("Java Basics");
     i1.createCourse("OOP");
     i2.createCourse("Python");
     i2.createCourse("SQL");

     // Students enroll
     s1.enrollCourse("Java Basics");
     s1.enrollCourse("Python");
     s2.enrollCourse("SQL");

     // View profiles
     s1.viewProfile();
     s2.viewProfile();
     i1.viewProfile();
     i2.viewProfile();
     admin.viewProfile();

     // Track progress
     s1.trackProgress();

     // Admin actions
     admin.removeUser(s2);

     // Courses
     Course c1 = new Course("Cyber Security", 40, 100);
     Course c2 = new Course("Machine Learning");
     c1.showDetails();
     c2.showDetails();
 }
}

