import java.util.ArrayList;
import java.util.Scanner;
class Course {
    String title;
    ArrayList<Quiz> quizzes = new ArrayList<>();
    ArrayList<Student> enrolledStudents = new ArrayList<>();

    Course(String title) {
        this.title = title;
    }
    void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
    }
    void enrollStudent(Student student) {
        enrolledStudents.add(student);
    }
    boolean isEnrolled(Student student) {
        return enrolledStudents.contains(student);
    }
    @Override
    public String toString() {
        return title + " (" + quizzes.size() + " quizzes)";
    }
}
class Quiz {
    String question;
    String answer;
    Quiz(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
    boolean checkAnswer(String userAnswer) {
        return userAnswer.trim().equalsIgnoreCase(answer.trim());
    }
    @Override
    public String toString() {
        return question;
    }
}
class Student {
    String name;
    ArrayList<Course> courses = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }
    void enroll(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.enrollStudent(this);
        }
    }
    boolean isEnrolled(Course course) {
        return courses.contains(course);
    }
    @Override
    public String toString() {
        return name;
    }
}
public class OnlineLearningPlatform {
    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static Student currentStudent = null;
    public static void main(String[] args) {
        seedData();
        System.out.print("Enter your name to login or register: ");
        String name = scanner.nextLine();
        currentStudent = findOrCreateStudent(name);
        while (true) {
            System.out.println("\nWelcome, " + currentStudent.name);
            System.out.println("1. View Available Courses");
            System.out.println("2. Enroll in Course");
            System.out.println("3. Take Quiz");
            System.out.println("4. View My Courses");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    viewCourses();
                    break;
                case 2:
                    enrollInCourse();
                    break;
                case 3:
                    takeQuiz();
                    break;
                case 4:
                    viewMyCourses();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    static void seedData() {
        Course javaCourse = new Course("Java Programming");
        javaCourse.addQuiz(new Quiz("What keyword is used to define a class in Java?", "class"));
        javaCourse.addQuiz(new Quiz("Which method is the entry point of a Java program?", "main"));
        courses.add(javaCourse);
        Course mathCourse = new Course("Basic Math");
        mathCourse.addQuiz(new Quiz("What is 2 + 2?", "4"));
        mathCourse.addQuiz(new Quiz("What is the square root of 16?", "4"));
        courses.add(mathCourse);
    }
    static Student findOrCreateStudent(String name) {
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) {
                return s;
            }
        }
        Student newStudent = new Student(name);
        students.add(newStudent);
        return newStudent;
    }
    static void viewCourses() {
        System.out.println("\nAvailable Courses:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }
    }
    static void enrollInCourse() {
        viewCourses();
        System.out.print("Enter course number to enroll: ");
        int num = Integer.parseInt(scanner.nextLine());

        if (num < 1 || num > courses.size()) {
            System.out.println("Invalid course number.");
            return;
        }
        Course course = courses.get(num - 1);
        if (currentStudent.isEnrolled(course)) {
            System.out.println("You are already enrolled in this course.");
        } else {
            currentStudent.enroll(course);
            System.out.println("Enrolled in " + course.title);
        }
    }
    static void takeQuiz() {
        if (currentStudent.courses.isEmpty()) {
            System.out.println("Enroll in a course first.");
            return;
        }

        System.out.println("\nYour Courses:");
        for (int i = 0; i < currentStudent.courses.size(); i++) {
            System.out.println((i + 1) + ". " + currentStudent.courses.get(i).title);
        }
        System.out.print("Choose course to take quiz: ");
        int courseNum = Integer.parseInt(scanner.nextLine());

        if (courseNum < 1 || courseNum > currentStudent.courses.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        Course course = currentStudent.courses.get(courseNum - 1);
        if (course.quizzes.isEmpty()) {
            System.out.println("No quizzes available for this course.");
            return;
        }
        int score = 0;
        for (Quiz quiz : course.quizzes) {
            System.out.println("\nQuestion: " + quiz.question);
            System.out.print("Your answer: ");
            String answer = scanner.nextLine();

            if (quiz.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + quiz.answer);
            }
        }
        System.out.println("\nQuiz finished. Your score: " + score + "/" + course.quizzes.size());
    }
    static void viewMyCourses() {
        if (currentStudent.courses.isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
            return;
        }

        System.out.println("\nMy Courses:");
        for (Course c : currentStudent.courses) {
            System.out.println("- " + c.title);
        }
    }
}
