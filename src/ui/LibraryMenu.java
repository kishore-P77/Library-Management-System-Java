package ui;

import java.util.Scanner;

import dao.BookDAO;
import dao.StudentDAO;
import model.Book;
import model.Student;
import dao.IssueBookDAO;
import model.IssueBook;
import java.time.LocalDate;
import dao.ReportDAO;

public class LibraryMenu {

    Scanner sc = new Scanner(System.in);

    BookDAO bookDAO = new BookDAO();
    StudentDAO studentDAO = new StudentDAO();

    // ================= MAIN MENU =================

    public void showMenu() {

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" LIBRARY MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Book Management");
            System.out.println("2. Student Management");
            System.out.println("3. Issue Book");
            System.out.println("4. View Issued Books");
            System.out.println("5. Return Book");
            System.out.println("6. Reports");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bookMenu();
                    break;

                case 2:
                    studentMenu();
                    break;

        case 3:
              issueBook();
             break;

        case 4:
             issueDAO.viewIssuedBooks();
             break;

        case 5:
              returnBook();
             break;

        case 6:
            reportsMenu();
            break;

        case 7:
            System.out.println("Thank You!");
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
            }
        }
    }

    // ================= BOOK MENU =================

    private void bookMenu() {

        while (true) {

            System.out.println("\n========== BOOK MANAGEMENT ==========");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Back");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

          switch(choice){

    case 1:
        bookMenu();
        break;

    case 2:
        studentMenu();
        break;

    case 3:
        issueBook();
        break;

    case 4:
        issueDAO.viewIssuedBooks();
        break;

    case 5:
        returnBook();
        break;

    case 6:
        reportsMenu();
        break;

    case 7:
        System.out.println("Thank You!");
        System.exit(0);

    default:
        System.out.println("Invalid Choice");
}
        }
    }

    // ================= STUDENT MENU =================

    private void studentMenu() {

        while (true) {

            System.out.println("\n========== STUDENT MANAGEMENT ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Back");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    studentDAO.viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    searchStudent();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // ================= BOOK METHODS =================

    private void addBook() {

        Book book = new Book();

        System.out.println("\n------ Add Book ------");

        System.out.print("Enter Title: ");
        book.setTitle(sc.nextLine());

        System.out.print("Enter Author: ");
        book.setAuthor(sc.nextLine());

        System.out.print("Enter Category: ");
        book.setCategory(sc.nextLine());

        System.out.print("Enter Quantity: ");
        book.setQuantity(sc.nextInt());

        bookDAO.addBook(book);
    }

    private void updateBook() {

        Book book = new Book();

        System.out.println("\n------ Update Book ------");

        System.out.print("Enter Book ID: ");
        book.setBookId(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter New Title: ");
        book.setTitle(sc.nextLine());

        System.out.print("Enter New Author: ");
        book.setAuthor(sc.nextLine());

        System.out.print("Enter New Category: ");
        book.setCategory(sc.nextLine());

        System.out.print("Enter New Quantity: ");
        book.setQuantity(sc.nextInt());

        bookDAO.updateBook(book);
    }

    private void deleteBook() {

        System.out.println("\n------ Delete Book ------");

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        bookDAO.deleteBook(id);
    }

    // ================= SEARCH MENU =================

    private void searchMenu() {

        System.out.println("\n========= SEARCH BOOK =========");
        System.out.println("1. Search by Book ID");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Author");
        System.out.println("4. Back");

        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1:

                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                bookDAO.searchById(id);
                break;

            case 2:

                System.out.print("Enter Title: ");
                String title = sc.nextLine();

                bookDAO.searchByTitle(title);
                break;

            case 3:

                System.out.print("Enter Author: ");
                String author = sc.nextLine();

                bookDAO.searchByAuthor(author);
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }

    // ================= STUDENT METHODS =================

    private void addStudent() {

        Student student = new Student();

        System.out.println("\n------ Add Student ------");

        System.out.print("Enter Name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter Department: ");
        student.setDepartment(sc.nextLine());

        System.out.print("Enter Year: ");
        student.setYear(sc.nextInt());
        sc.nextLine();

        System.out.print("Enter Phone: ");
        student.setPhone(sc.nextLine());

        studentDAO.addStudent(student);
    }

    IssueBookDAO issueDAO = new IssueBookDAO();
    private void issueBook() {

    IssueBook issue = new IssueBook();

    System.out.println("\n========== ISSUE BOOK ==========");

    System.out.print("Enter Book ID: ");
    int bookId = sc.nextInt();

    if (!bookDAO.isBookAvailable(bookId)) {
        System.out.println("Book not available or quantity is 0.");
        return;
    }

    System.out.print("Enter Student ID: ");
    int studentId = sc.nextInt();

    if (!studentDAO.studentExists(studentId)) {
        System.out.println("Student ID not found.");
        return;
    }

    issue.setBookId(bookId);
    issue.setStudentId(studentId);

    issue.setIssueDate(LocalDate.now());
    issue.setDueDate(LocalDate.now().plusDays(15));
    issue.setStatus("Issued");

    issueDAO.issueBook(issue);

    bookDAO.decreaseQuantity(bookId);
}

private void returnBook() {

    System.out.println("\n========== RETURN BOOK ==========");

    System.out.print("Enter Issue ID: ");
    int issueId = sc.nextInt();

    int bookId = issueDAO.getBookId(issueId);

    if (bookId == -1) {

        System.out.println("Invalid Issue ID.");

        return;
    }

    issueDAO.returnBook(issueId);

    bookDAO.increaseQuantity(bookId);
}
ReportDAO reportDAO = new ReportDAO();

private void reportsMenu() {

    while (true) {

        System.out.println("\n========== REPORTS ==========");

        System.out.println("1. Total Books");
        System.out.println("2. Total Students");
        System.out.println("3. Total Issued Books");
        System.out.println("4. Available Books");
        System.out.println("5. Back");

        System.out.print("Enter Choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                reportDAO.totalBooks();
                break;

            case 2:
                reportDAO.totalStudents();
                break;

            case 3:
                reportDAO.totalIssuedBooks();
                break;

            case 4:
                reportDAO.availableBooks();
                break;

            case 5:
                return;

            default:
                System.out.println("Invalid Choice");
        }
    }
}
private void updateStudent() {

    Student student = new Student();

    System.out.println("\n------ Update Student ------");

    System.out.print("Enter Student ID: ");
    student.setStudentId(sc.nextInt());
    sc.nextLine();

    System.out.print("Enter New Name: ");
    student.setName(sc.nextLine());

    System.out.print("Enter New Department: ");
    student.setDepartment(sc.nextLine());

    System.out.print("Enter New Year: ");
    student.setYear(sc.nextInt());
    sc.nextLine();

    System.out.print("Enter New Phone: ");
    student.setPhone(sc.nextLine());

    studentDAO.updateStudent(student);
}
private void deleteStudent() {

    System.out.println("\n------ Delete Student ------");

    System.out.print("Enter Student ID: ");

    int id = sc.nextInt();

    studentDAO.deleteStudent(id);
}
private void searchStudent() {

    System.out.println("\n------ Search Student ------");

    System.out.print("Enter Student ID: ");

    int id = sc.nextInt();

    studentDAO.searchStudent(id);
}
}