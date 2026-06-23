import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    static Officer head = new Officer(); // for officer  class
    public static Scanner scanner = new Scanner(System.in); // global Scanner for user input

    public static void main(String[] args) {
        // starting  loop for the program which starts the login.
        //make sure to make an id first in order to get login
        while (true) {
            // Display main menu options
            System.out.println("PRESS: ");
            System.out.println("1 to Login\n2 to create id\n3 to return. ");
            int n = scanner.nextInt(); // Read user option for log in or other
            switch (n) {
                case 1:
                    logIn(); // Call the login method
                    break;
                case 2:
                    newLogin(); // Call method to create a new login ID
                    break;
                case 3:
                    System.out.println("Exit"); // Exit and return for no execution for later functions
                    return;

            }
        }
    }
    static void newLogin() {
        System.out.print("Enter new  Username: ");
        scanner.nextLine(); // Clear buffer
        String username = scanner.nextLine(); // Read username
        System.out.print("Enter new  Password: ");
        String password = scanner.nextLine(); // Read password
        String finalString = username + "," + password;//made to write in log in
        writeLogInFile(finalString); // Write new login to file
        System.out.println("Congratulations "+username); // Confirmation message
    }


    static void logIn() {
        List<Officer> officerList = readLogInFile(); // Read officer login details

        // Prompt user for username and password
        System.out.print("Username  : ");
        String username = scanner.next();
        System.out.print("Password : ");
        String password = scanner.next();

        boolean right = false; // created to get into next step after password and user check

        // Check credentials against the stored officers
        for (Officer officer : officerList) {
            if (officer.compareUsername(username) && officer.comparePassword(password)) {
                System.out.println("Logged in successfully!"); // Successful login message
                right = true;//this being true means we will be  able to go to next function
            }
        }

        if (right) {
            //  login  functionality here
            boolean c = true; // get it by password and username right
            while (c) {
                // Display management options after login
                System.out.println("1. Add new student");
                System.out.println("2. View existing student information");
                System.out.println("3. Assign course to an existing student");
                System.out.println("4. Go back to main menu");

                int option = scanner.nextInt(); // Read user option
                switch (option) {
                    case 1:
                        addNewStudent(); // Call method to add a new student
                        break;
                    case 2:
                        viewStudent(); // Call method to view student details
                        break;
                    case 3:
                        assignCourse(); // Call method to assign a course to a student
                        break;
                    case 4:
                        c= false; // End session and return to main menu
                        break;
                }
            }
        } else {
            System.out.println("Invalid username or password"); // Invalid login message
        }
    }
    static void writeLogInFile(String line)//for saving log in information
    {
        try (RandomAccessFile raf = new RandomAccessFile("login.txt", "rw")) {
            raf.seek(raf.length()); // Move to the end of the file
            raf.writeBytes(line + "\n"); // Write login info
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: login.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to write to login file.");
            ex.printStackTrace(); // Exception handling
        }
    }

    static List<Officer> readLogInFile() {
        List<Officer> officerList = new ArrayList<>(); // List to hold officer data
        try (RandomAccessFile raf = new RandomAccessFile("login.txt", "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] arr = line.split(","); // Split line into parts
                if (arr.length == 2) { // Ensure correct data format
                    Officer officer = new Officer(arr[0], arr[1]);
                    officerList.add(officer); // Add officer to list
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: login.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to read login file.");
            ex.printStackTrace(); // Exception handling
        }
        return officerList; // Return list of officers
    }
    static void addNewStudent() {
        // Create a new Student object to add students information which one we created login id
        Student newStudent = new Student();

        // Prompt for student information
        System.out.print("Student ID: ");
        newStudent.setId(scanner.nextInt());

        // Clear the newline character after nextInt
        scanner.nextLine();

        System.out.print("Name: ");
        newStudent.setName(scanner.nextLine());

        System.out.print("Password: ");
        newStudent.setPassword(scanner.nextLine());

        System.out.print("Program: ");
        newStudent.setProgram(scanner.nextLine());

        System.out.print("Batch: ");
        newStudent.setBatch(scanner.nextInt());

        System.out.print("CGPA: ");
        newStudent.setCgpa(scanner.nextDouble());

        // Write student data to file
        writeStudentFile(newStudent);//send here to save data in file student.txt which is created there
        System.out.println("Student added successfully!"); // Confirmation message
    }

    static void writeStudentFile(Student student) {
        // uses object information of  add new student
        String line = student.getId() + "," +
                student.getName() + "," +
                student.getPassword() + "," +
                student.getProgram() + "," +
                student.getBatch() + "," +
                student.getCgpa();// kept all data in this string
        try (RandomAccessFile raf = new RandomAccessFile("students.txt", "rw")) {
            raf.seek(raf.length()); // Move to the end of the file
            raf.writeBytes(line + '\n'); // Write student info
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: students.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to write to student file.");
            ex.printStackTrace(); // Exception handling
        }
    }

    static List<Student> readStudentFile() {
        List<Student> studentList = new ArrayList<>(); // List to hold student data
        try (RandomAccessFile raf = new RandomAccessFile("students.txt", "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] arr = line.split(","); // Split line into parts
                if (arr.length == 6) { // Ensure correct data format
                    int id = Integer.parseInt(arr[0]);
                    String name = arr[1];
                    String password = arr[2]; // Read but not used outside
                    String program = arr[3];
                    int batch = Integer.parseInt(arr[4]);// parsed as an integer to obtain the student's ID
                    double cgpa = Double.parseDouble(arr[5]);
                    Student student = new Student();
                    student.setId(id);
                    student.setName(name);
                    student.setPassword(password);
                    student.setProgram(program);
                    student.setBatch(batch);
                    student.setCgpa(cgpa);
                    studentList.add(student); // Add student to list
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: students.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to read student file.");
            ex.printStackTrace(); // Exception handling
        }
        return studentList; // Return list of students
    }
    static void viewStudent() {
        List<Student> studentList = readStudentFile();// Read student data
        boolean found = false;//to find student by id
        if (studentList.isEmpty()) {
            System.out.println("Currently, there is no student information."); // No student message
            return;
        }
        // Prompt for student ID to view
        System.out.print("Enter ID to view student details: ");
        int id = scanner.nextInt();
        // Search for student by ID
        for (Student student : studentList) {
            if (student.getId() == id) {
                // Display student details
                System.out.println(student); // Using toString() method from student class
                System.out.println("Courses taken: ");
                viewStudentCourses(student.getId()); // Show courses for this student
            }
            found = true;//student found
        }
        if(found == false)
        //student not found
        {
            System.out.println("There is no student with this id");
        }
    }
    static void viewStudentCourses(int studentId)//called in view student
    {
        List<StudentCourse> courseList = readCourseFile(); // Read course data
        for (StudentCourse course : courseList) {
            if (course.getId() == studentId) {
                System.out.println(course.getCourse()); // Display course name
            }}}

    static void assignCourse() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt(); // Read student ID
        List<Student> studentList = readStudentFile(); // Read student data
        boolean found = false; // Flag for found status

        // Search for student by ID
        for (Student student : studentList) {
            if (student.getId() == id) {
                System.out.print("Enter the course you would like to add: ");
                scanner.nextLine(); // Clear buffer
                String course = scanner.nextLine();
                String finalString = id + "," + course;
                writeCourseFile(finalString); // Write course data to file
                System.out.println("Course assigned successfully!"); // Confirmation message
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("There is no student with such ID."); // Not found message
        }
    }
    static void writeCourseFile(String line) {
        try (RandomAccessFile raf = new RandomAccessFile("course.txt", "rw")) {
            raf.seek(raf.length()); // Move to the end of the file
            raf.writeBytes(line + "\n"); // Write course info
        } catch (FileNotFoundException ex) {
            System.out.println("File not found: course.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to write to course file.");
            ex.printStackTrace(); // Exception handling
        }
    }

    static List<StudentCourse> readCourseFile() {
        List<StudentCourse> studentCourseList = new ArrayList<>(); // List to hold course data
        try (RandomAccessFile raf = new RandomAccessFile("course.txt", "r")) {
            String line;
            while ((line = raf.readLine()) != null) {
                String[] arr = line.split(","); // Split line into parts
                if (arr.length == 2) { // Ensure correct data format
                    int id = Integer.parseInt(arr[0]);
                    String course = arr[1];
                    studentCourseList.add(new StudentCourse(id, course)); // Add course to list
                }}}
        catch (FileNotFoundException ex) {
            System.out.println("File not found: course.txt");
            ex.printStackTrace(); // Exception handling
        } catch (IOException ex) {
            System.out.println("Failed to read course file.");
            ex.printStackTrace(); // Exception handling
        }
        return studentCourseList; // Return list of courses
    }}