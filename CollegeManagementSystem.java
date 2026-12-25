import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/*
 * COLLEGE MANAGEMENT SYSTEM — 5-DAY BUILD TEMPLATE
 *
 * Day 1: Repo setup, structures, global pointers/state, helpers, file loaders, main()
 * Day 2: Admin login, Admin home, Student management, Fee management
 * Day 3: Admin marks, Admin staff management, Student login & portal
 * Day 4: Staff login & portal, validation/edge-case hardening
 * Day 5: Cleanup, test pass, README/docs, v1.0-submission tag
 */
public class CollegeManagementSystem {

    // =====================================================================
    // [DAY 1]                      STRUCTURES
    // =====================================================================

    static class Node {
        String name, id, branch, pass, contact;
        int year;
        Node next;
    }

    static class Payment {
        String studentid;
        int busfees, libraryfees, labfees, examfees;
        String datetime;
        int transid;
        Payment next1;
    }

    static class StudentIds {
        String studentid;
        StudentIds nextstu;
    }

    static class Marks1 {
        int sem;
        int sub_1, sub_2, sub_3, sub_4, sub_5, sub_6;
        int lab_1, lab_2;
        String studentid;
        Marks1 next2;
    }

    // =====================================================================
    // [DAY 1]                  GLOBAL POINTERS & STATE
    // =====================================================================

    static Node first = null, last = null;
    static Payment head = null, tail = null;
    static Marks1 begin = null, end = null;
    static StudentIds top = null, bottom = null;

    static Scanner input = new Scanner(System.in);

    static int modifyflag = 0;
    static int stu_loadstatus = 0, pay_loadstatus = 0, mar_loadstatus = 0, ids_loadstatus = 0;
    static int studentrecordnumber = 0, paymentrecordnumber = 0, trans = 0;

    static final String[] MONTH_NAMES = {
        "Jan", "Feb", "Mar", "Apr", "May", "Jun",
        "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    // =====================================================================
    // [DAY 1]              INPUT, DATE & LINKED-LIST HELPERS
    // =====================================================================

    static String readText() {
        return input.nextLine().trim();
    }

    static String readWord() {
        return readText().replace(' ', '_');
    }

    static int readNumber() {
        while (true) {
            try {
                return Integer.parseInt(readText());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }

    static void pressEnterToContinue() {
        System.out.print("Press Enter to continue...");
        input.nextLine();
    }

    static String getcurrentdatetime() {
        SimpleDateFormat format = new SimpleDateFormat("EEE MMM dd HH:mm:ss yyyy", Locale.ENGLISH);
        return format.format(new Date());
    }

    static void appendstudent(Node newnode) { /* Day 1 */

        newnode.next=null;
        if(first==null){
            first=last=newnode;
        }
        else{
            last.next=newnode;
            last=newnode;
        }
     }
    static void appendpayment(Payment newpay) { /* Day 1 */ 
        newpay.next1=null;
        if(head==null){
            head=tail=newpay;
        }
        else{
            tail.next1=newpay;
            tail=newpay;
        }
    }
    static void appendid(StudentIds newstudent) { /* Day 1 */ 
        newstudent.nextstu=null;
        if(top==null){
            top=bottom=newstudent;
        }
        else{
            bottom.nextstu=newstudent;
            bottom=newstudent;
        }
    }
    static void appendmarks(Marks1 newmarks) { /* Day 1 */ 
        newmarks.next2=null;
        if(begin==null){
            begin=end=newmarks;
        }
        else{
            end.next2=newmarks;
            end=newmarks;
        }
    }

    static String paymentline(Payment pay) {
        return pay.studentid + " " + pay.busfees + " " + pay.libraryfees + " "
                + pay.labfees + " " + pay.examfees + " " + pay.datetime + " " + pay.transid;
}


    // =====================================================================
    // [DAY 1 & DAY 4]                  VALIDATIONS
    // =====================================================================

     // Day 1 (basic check) -> Day 4 (edge cases)
    

    static int check(int a, String b) {
        if (a == 1) {
            if (b.length() == 0) {
                return 1;
            }
            for (int i = 0; i < b.length(); i++) {
                char c = b.charAt(i);
                if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                    return 1;
                }
            }
        }
        if (a == 2) {
            if (b.length() == 0) {
                return 1;
            }
            for (int i = 0; i < b.length(); i++) {
                char c = b.charAt(i);
                if (c < '0' || c > '9') {
                    return 1;
                }
            }
        }
        if (a == 3) {
            Node key = first;
            while (key != null) {
                if (key.id.equals(b)) {
                    return 1;
                }
                key = key.next;
            }
        }
        return 0;
    }

    // =====================================================================
    // [DAY 1]                   LOAD LINKED LISTS
    // =====================================================================

    static void loadrecordcount() { /* Day 1 */ 
        try{
            Scanner fp = new Scanner(new File("recordcount.txt"));
            studentrecordnumber = fp.nextInt();
            paymentrecordnumber = fp.nextInt();
            trans  = fp.nextInt();
            fp.close();
        }
        catch(FileNotFoundException e){
            studentrecordnumber =0;
            paymentrecordnumber =0;
            trans =0;
        }
        catch(NoSuchElementException e){
            studentrecordnumber =0;
            paymentrecordnumber =0;
            trans=0;

        }
    }
    static void loadstudentLL() { /* Day 1 */ 

        loadrecordcount();;
        int linecount=0;
        first=null;
        last=null;
        try{
            Scanner fp = new Scanner(new File("details.txt"));
            while(fp.hasNext()){
                Node newnode = new Node();
                newnode.name = fp.next();
                newnode.id = fp.next();
                newnode.branch = fp.next();
                newnode.pass = fp.next();
                newnode.contact = fp.next();
                newnode.year = fp.nextInt();
                appendstudent(newnode);
                linecount++;
            }
            fp.close();
        }
        catch(FileNotFoundException e){
            last=null;
        }
        studentrecordnumber = linecount;

    }
    static void loadpaymentLL() {
        loadrecordcount();
        int linecount = 0;
        head = null;
        tail = null;
        try {
            Scanner fp = new Scanner(new File("payments.txt"));
            while (fp.hasNext()) {
                Payment newpay = new Payment();
                newpay.studentid = fp.next();
                newpay.busfees = fp.nextInt();
                newpay.libraryfees = fp.nextInt();
                newpay.labfees = fp.nextInt();
                newpay.examfees = fp.nextInt();
                // the date and time is stored as 5 words: Sat Jun 10 12:06:03 2017
                String datetime = fp.next();
                for (int i = 0; i < 4; i++) {
                    datetime = datetime + " " + fp.next();
                }
                newpay.datetime = datetime;
                newpay.transid = fp.nextInt();
                if (newpay.transid > trans) {
                    trans = newpay.transid;
                }
                appendpayment(newpay);
                linecount++;
            }
            fp.close();
        } catch (FileNotFoundException e) {
            tail = null;
        }
        paymentrecordnumber = linecount;
    }
    static void loadmarksLL() {
        begin = null;
        end = null;
        try {
            Scanner fp = new Scanner(new File("marks_details.txt"));
            while (fp.hasNext()) {
                Marks1 newnode = new Marks1();
                newnode.studentid = fp.next();
                newnode.sem = fp.nextInt();
                newnode.sub_1 = fp.nextInt();
                newnode.sub_2 = fp.nextInt();
                newnode.sub_3 = fp.nextInt();
                newnode.sub_4 = fp.nextInt();
                newnode.sub_5 = fp.nextInt();
                newnode.sub_6 = fp.nextInt();
                newnode.lab_1 = fp.nextInt();
                newnode.lab_2 = fp.nextInt();
                appendmarks(newnode);
            }
            fp.close();
        } catch (FileNotFoundException e) {
            begin = null;
            end = null;
        }
    }
    static void loadidll() {
        top = null;
        bottom = null;
        try {
            Scanner fp = new Scanner(new File("studentids.txt"));
            while (fp.hasNext()) {
                StudentIds newstudent = new StudentIds();
                newstudent.studentid = fp.next();
                appendid(newstudent);
            }
            fp.close();
        } catch (FileNotFoundException e) {
            top = null;
            bottom = null;
        }
    }

    // =====================================================================
    // [DAY 1]                       MAIN FUNCTION
    // =====================================================================

    public static void main(String[] args) {
        modifyflag = 0;
        int choice;
        do {
            System.out.println("\n----------COLLEGE MANAGEMENT SYSTEM----------");
            System.out.println("\t1. Administrator");
            System.out.println("\t2. Staff");
            System.out.println("\t3. Student");
            System.out.println("\t4. Exit");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    adminlogin();
                    break;
                case 2:
                    stafflogin();
                    break;
                case 3:
                    studentlogin();
                    break;
                case 4:
                    System.out.println("Thank you. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    // =====================================================================
    // [DAY 2]                   ADMIN MODULE — LOGIN & HOME
    // =====================================================================

    static void adminlogin() {
        // System.out.println("[TODO Day 2: adminlogin]");

        try{
            Scanner fp = new Scanner(new File("validate.txt"));
            String adminId = fp.next();
            String adminPassword = fp.next();
            fp.close();

            System.out.print("Enter Admin Id: ");
            String enteredId = readWord();
            System.out.print("Enter Password: ");
            String enteredPassword  = readWord();

            if(enteredId.equals(adminId) && enteredPassword.equals(adminPassword)){
                helloadmin(adminId);
            }
            else{
                System.out.println("Invalid credentials.");
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("There is no admin. Contact the software developers.");
        } catch (NoSuchElementException e) {
            System.out.println("There is no admin. Contact the software developers.");
        }
    }

    static void helloadmin(String adminname) {
        int choice;
        do {
            System.out.println();
            System.out.println("----------WELCOME " + adminname + "----------");
            System.out.println("\t1. Student management");
            System.out.println("\t2. Staff management");
            System.out.println("\t3. Fee management");
            System.out.println("\t4. Marks Details");
            System.out.println("\t5. Logout");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    studentmanagement();
                    break;
                case 2:
                    staffmanagement();
                    break;
                case 3:
                    feemanagement();
                    break;
                case 4:
                    marksdetails();
                    break;
                case 5:
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }

    // =====================================================================
    // [DAY 2]             ADMIN — STUDENT MANAGEMENT
    // =====================================================================

    static void studentmanagement() {
        if (stu_loadstatus == 0) {
            loadstudentLL();
            stu_loadstatus = 1;
        }
        if (pay_loadstatus == 0) {
            loadpaymentLL();
            pay_loadstatus = 1;
        }
        if (ids_loadstatus == 0) {
            loadidll();
            ids_loadstatus = 1;
        }

        int choice;
        do {
            System.out.println();
            System.out.println("----------STUDENT MANAGEMENT----------");
            System.out.println("\t1. ADD STUDENT");
            System.out.println("\t2. MODIFY STUDENT DATA");
            System.out.println("\t3. DELETE STUDENT DATA");
            System.out.println("\t4. DISPLAY EXISTING DATA");
            System.out.println("\t5. SEARCH EXISTING DATA");
            System.out.println("\t6. SAVE AND EXIT");
            System.out.println("\t7. EXIT");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    addstudent();
                    break;
                case 2:
                    modifydata();
                    break;
                case 3:
                    deletestudent();
                    break;
                case 4:
                    displaystudentdetails();
                    break;
                case 5:
                    searchstudent();
                    break;
                case 6:
                    saveandexit();
                    break;
                case 7:
                    if (modifyflag == 1) {
                        System.out.print("There are unsaved changes. Save them before leaving? y/n ");
                        String answer = readText();
                        if (answer.equalsIgnoreCase("y")) {
                            saveandexit();
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6 && choice != 7);
    }
    static void addstudent() {
        Node newnode = new Node();
        Payment initialisefee = new Payment();
        StudentIds newstudent = new StudentIds();

        System.out.print("Enter name: ");
        newnode.name = readWord();
        while (check(1, newnode.name) == 1) {
            System.out.print("Invalid name (letters only, no spaces). Enter name again: ");
            newnode.name = readWord();
        }

        System.out.print("Enter ID: ");
        newnode.id = readWord();
        while (newnode.id.length() == 0 || check(3, newnode.id) == 1) {
            System.out.print("ID is empty or already exists. Enter ID again: ");
            newnode.id = readWord();
        }

        System.out.print("Enter Branch: ");
        newnode.branch = readWord();

        System.out.print("Enter Password: ");
        newnode.pass = readWord();

        System.out.print("Enter Contact: ");
        newnode.contact = readWord();
        while (check(2, newnode.contact) == 1) {
            System.out.print("Invalid contact (digits only). Enter contact again: ");
            newnode.contact = readWord();
        }

        System.out.print("Enter year: ");
        newnode.year = readNumber();

        // store the student in the node list
        appendstudent(newnode);
        studentrecordnumber++;

        // store the student id in the studentids list
        newstudent.studentid = newnode.id;
        appendid(newstudent);

        // give the student the default (full) fees, with transaction id 0
        initialisefee.studentid = newnode.id;
        initialisefee.busfees = 20000;
        initialisefee.libraryfees = 5000;
        initialisefee.labfees = 10000;
        initialisefee.examfees = 1000;
        initialisefee.datetime = getcurrentdatetime();
        initialisefee.transid = 0;
        appendpayment(initialisefee);
        paymentrecordnumber++;

        modifyflag = 1;
        System.out.println("Student added (choose SAVE AND EXIT to store it in the file).");
    }
    static void modifydata() {
        Node key = first;
        System.out.print("Enter student id: ");
        String studentid = readWord();

        while (key != null && !key.id.equals(studentid)) {
            key = key.next;
        }
        if (key == null) {
            System.out.println("No student with ID " + studentid + " exists.");
            return;
        }

        while (true) {
            System.out.println("Current Data:");
            System.out.println(" " + key.name + " " + key.id + " " + key.branch + " "
                    + key.pass + " " + key.contact + " " + key.year);
            System.out.print("Do you want to modify the above data:y/n ");
            String answer = readText();
            if (!answer.equalsIgnoreCase("y")) {
                break;
            }

            System.out.println("Update:");
            System.out.println(" 1.Name  2.ID  3.Branch  4.Password  5.Contact number  6.Year");
            System.out.print("Enter your choice: ");
            int choice = readNumber();

            if (choice == 1) {
                System.out.print("Enter new name: ");
                String newname = readWord();
                if (check(1, newname) == 1) {
                    System.out.println("Invalid name (letters only, no spaces). Not changed.");
                } else {
                    key.name = newname;
                    modifyflag = 1;
                }
            } else if (choice == 2) {
                System.out.print("Enter new ID: ");
                String newid = readWord();
                if (newid.length() == 0 || check(3, newid) == 1) {
                    System.out.println("ID is empty or already exists. Not changed.");
                } else {
                    // the same id is also used in the payments list and the studentids list
                    Payment pay = head;
                    while (pay != null) {
                        if (pay.studentid.equals(key.id)) {
                            pay.studentid = newid;
                        }
                        pay = pay.next1;
                    }
                    StudentIds idnode = top;
                    while (idnode != null) {
                        if (idnode.studentid.equals(key.id)) {
                            idnode.studentid = newid;
                        }
                        idnode = idnode.nextstu;
                    }
                    key.id = newid;
                    modifyflag = 1;
                }
            } else if (choice == 3) {
                System.out.print("Enter new branch: ");
                key.branch = readWord();
                modifyflag = 1;
            } else if (choice == 4) {
                System.out.print("Enter new password: ");
                key.pass = readWord();
                modifyflag = 1;
            } else if (choice == 5) {
                System.out.print("Enter new contact number: ");
                String newcontact = readWord();
                if (check(2, newcontact) == 1) {
                    System.out.println("Invalid contact (digits only). Not changed.");
                } else {
                    key.contact = newcontact;
                    modifyflag = 1;
                }
            } else if (choice == 6) {
                System.out.print("Enter new year: ");
                key.year = readNumber();
                modifyflag = 1;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }   
    static void deletestudent() {
        Node key = first;
        Node prev = null;

        System.out.print("Delete Record of\nStudent ID: ");
        String studentid = readWord();

        while (key != null && !key.id.equals(studentid)) {
            prev = key;
            key = key.next;
        }
        if (key == null) {
            System.out.println("No student with ID " + studentid + " exists.");
            return;
        }

        if (key == first) {
            first = first.next;
            if (first == null) {
                last = null;
            }
        } else {
            prev.next = key.next;
            if (key == last) {
                last = prev;
            }
        }
        studentrecordnumber--;

        // remove the student's fee records from the payments list
        Payment pay = head;
        Payment prevpay = null;
        while (pay != null) {
            if (pay.studentid.equals(studentid)) {
                if (prevpay == null) {
                    head = pay.next1;
                } else {
                    prevpay.next1 = pay.next1;
                }
                if (pay == tail) {
                    tail = prevpay;
                }
                paymentrecordnumber--;
            } else {
                prevpay = pay;
            }
            pay = pay.next1;
        }

        // remove the student's id from the studentids list
        StudentIds idnode = top;
        StudentIds previd = null;
        while (idnode != null && !idnode.studentid.equals(studentid)) {
            previd = idnode;
            idnode = idnode.nextstu;
        }
        if (idnode != null) {
            if (previd == null) {
                top = top.nextstu;
                if (top == null) {
                    bottom = null;
                }
            } else {
                previd.nextstu = idnode.nextstu;
                if (idnode == bottom) {
                    bottom = previd;
                }
            }
        }

        modifyflag = 1;
        System.out.println("Student deleted (choose SAVE AND EXIT to update the file).");
    }

    static void saveandexit() {
        updaterecords();
        try {
            PrintWriter paymentsfile = new PrintWriter(new FileWriter("payments.txt"));
            Payment pays = head;
            while (pays != null) {
                paymentsfile.println(paymentline(pays));
                pays = pays.next1;
            }
            paymentsfile.close();

            PrintWriter detailsfile = new PrintWriter(new FileWriter("details.txt"));
            Node temp = first;
            while (temp != null) {
                detailsfile.println(temp.name + " " + temp.id + " " + temp.branch + " "
                        + temp.pass + " " + temp.contact + " " + temp.year);
                temp = temp.next;
            }
            detailsfile.close();

            PrintWriter idsfile = new PrintWriter(new FileWriter("studentids.txt"));
            StudentIds idnode = top;
            while (idnode != null) {
                idsfile.println(idnode.studentid);
                idnode = idnode.nextstu;
            }
            idsfile.close();

            modifyflag = 0;
            System.out.println("All data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving the files: " + e.getMessage());
        }
    }    static void updaterecords() {
        try {
            PrintWriter fp = new PrintWriter(new FileWriter("recordcount.txt"));
            fp.println(studentrecordnumber + " " + paymentrecordnumber + " " + trans);
            fp.close();
        } catch (IOException e) {
            System.out.println("Error while writing recordcount.txt: " + e.getMessage());
        }
    }      static void displaystudentdetails() {
        Node temp = first;
        Payment pays = head;

        System.out.println("CURRENT DATA");
        System.out.println("Student Data");
        if (temp == null) {
            System.out.println("No students.");
        }
        while (temp != null) {
            System.out.println("Name: " + temp.name + " ID: " + temp.id + " Branch: " + temp.branch
                    + " Password: " + temp.pass + " Contact: " + temp.contact + " Year: " + temp.year);
            temp = temp.next;
        }

        System.out.println();
        System.out.println("Payment data:");
        if (pays == null) {
            System.out.println("No payments.");
        }
        while (pays != null) {
            System.out.println("ID: " + pays.studentid + " Bus: " + pays.busfees
                    + " Library: " + pays.libraryfees + " Lab: " + pays.labfees
                    + " Exam: " + pays.examfees + " DateTime: " + pays.datetime
                    + " TransID: " + pays.transid);
            pays = pays.next1;
        }
        System.out.println();
        pressEnterToContinue();
    }
    static void searchstudent() {
        Node key = null;
        int found = 0;

        System.out.println("How do you want to perform search:");
        System.out.println("1.Branchwise");
        System.out.println("2.Year wise");
        System.out.println("3.Branch & Year wise");
        System.out.println("4.RollNo wise");
        System.out.print("Enter your choice: ");
        int choice = readNumber();

        if (choice == 1) {
            key = first;
            System.out.print("Enter student branch: ");
            String branch = readWord();
            while (key != null) {
                if (key.branch.equalsIgnoreCase(branch)) {
                    display_node(key);
                    found++;
                }
                key = key.next;
            }
        } else if (choice == 2) {
            key = first;
            System.out.print("Enter the year: ");
            int year = readNumber();
            while (key != null) {
                if (key.year == year) {
                    display_node(key);
                    found++;
                }
                key = key.next;
            }
        } else if (choice == 3) {
            key = first;
            System.out.print("Enter branch: ");
            String branch = readWord();
            System.out.print("Enter year: ");
            int year = readNumber();
            while (key != null) {
                if (key.year == year && key.branch.equalsIgnoreCase(branch)) {
                    display_node(key);
                    found++;
                }
                key = key.next;
            }
        } else if (choice == 4) {
            key = first;
            System.out.print("Enter student ID: ");
            String studentid = readWord();
            while (key != null) {
                if (key.id.equals(studentid)) {
                    display_node(key);
                    found++;
                }
                key = key.next;
            }
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        if (found == 0) {
            System.out.println("No matching student found.");
        }
        pressEnterToContinue();
    }
    static void display_node(Node key) {
        System.out.println("Name: " + key.name + "   ID: " + key.id + "   Branch: " + key.branch
                + "   Year: " + key.year + "   Contact: " + key.contact);
    }
    // =====================================================================
    // [DAY 2]               ADMIN — FEE MANAGEMENT
    // =====================================================================

    static void feemanagement() {
        if (pay_loadstatus == 0) {
            loadpaymentLL();
            pay_loadstatus = 1;
        }

        int choice;
        do {
            System.out.println();
            System.out.println("----------FEE MANAGEMENT----------");
            System.out.println("\t1. Make Payment");
            System.out.println("\t2. View Payment History");
            System.out.println("\t3. Display Dues");
            System.out.println("\t4. Display All Dues");
            System.out.println("\t5. Exit");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    makepayment();
                    break;
                case 2:
                    viewhistory();
                    break;
                case 3:
                    System.out.print("Enter student ID: ");
                    String studentid = readWord();
                    displaydues(studentid);
                    pressEnterToContinue();
                    break;
                case 4:
                    displayalldues();
                    pressEnterToContinue();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }
    
    static void display_payment(Payment key) {
        System.out.println("ID: " + key.studentid + " BusFees:" + key.busfees
                + " LibraryFees:" + key.libraryfees + " LabFees:" + key.labfees
                + " ExamFees:" + key.examfees);
        System.out.println(" Made on:" + key.datetime + "  TransactionID:" + key.transid);
    }
    
    static void makepayment() {
        System.out.print("Enter student ID: ");
        String studentid = readWord();

        Payment key = head;
        Payment p2 = null;      // last payment record of this student
        while (key != null) {
            if (key.studentid.equals(studentid)) {
                p2 = key;
            }
            key = key.next1;
        }
        if (p2 == null) {
            System.out.println("No student with ID " + studentid + " exists.");
            return;
        }

        System.out.println("Pay");
        System.out.println("\t1.Bus Fees");
        System.out.println("\t2.Library Fees");
        System.out.println("\t3.Laboratory Fees");
        System.out.println("\t4.Exam Fees");
        System.out.print("Enter your choice: ");
        int choice = readNumber();
        if (choice < 1 || choice > 4) {
            System.out.println("Invalid choice.");
            return;
        }

        System.out.print("Enter the amount paid: ");
        int amount = readNumber();

        // new record = copy of the last record, with the paid amount subtracted
        Payment newpay = new Payment();
        newpay.studentid = p2.studentid;
        newpay.busfees = p2.busfees;
        newpay.libraryfees = p2.libraryfees;
        newpay.labfees = p2.labfees;
        newpay.examfees = p2.examfees;

        trans++;
        paymentrecordnumber++;

        if (choice == 1) {
            newpay.busfees = newpay.busfees - amount;
        } else if (choice == 2) {
            newpay.libraryfees = newpay.libraryfees - amount;
        } else if (choice == 3) {
            newpay.labfees = newpay.labfees - amount;
        } else {
            newpay.examfees = newpay.examfees - amount;
        }
        newpay.transid = trans;
        newpay.datetime = getcurrentdatetime();

        appendpayment(newpay);

        // store the new record in payments.txt and update the record count file
        try {
            PrintWriter fp = new PrintWriter(new FileWriter("payments.txt", true));
            fp.println(paymentline(newpay));
            fp.close();
        } catch (IOException e) {
            System.out.println("Error while writing payments.txt: " + e.getMessage());
        }
        updaterecords();

        System.out.println("Payment done. Transaction ID: " + trans);
    }
    
    static void viewhistory() {
        System.out.println("View Transaction History");
        System.out.println("\t1. Of Student With ID:");
        System.out.println("\t2. With Transaction ID:");
        System.out.println("\t3. Made On Date");
        System.out.print("Enter your choice: ");
        int choice = readNumber();

        Payment key = head;
        int found = 0;

        if (choice == 2) {
            System.out.print("Enter transaction ID: ");
            int transactionid = readNumber();
            
            while (key != null) {
                if (key.transid == transactionid) {
                    display_payment(key);
                    found++;
                }
                key = key.next1;
            }
            if (found == 0) {
                System.out.println("Transaction not found.");
            }
        } else if (choice == 1) {
            System.out.print("Enter ID: ");
            String studentid = readWord();
            while (key != null) {
                if (key.studentid.equals(studentid)) {
                    display_payment(key);
                    found++;
                }
                key = key.next1;
            }
            if (found == 0) {
                System.out.println("Student not found.");
            }
        } else if (choice == 3) {
            System.out.print("Enter month (mm): ");
            int month = readNumber();
            System.out.print("Enter date (dd): ");
            int day = readNumber();
            if (month < 1 || month > 12) {
                System.out.println("Invalid month.");
                return;
            }
            String daytext = "" + day;
            if (day < 10) {
                daytext = "0" + day;
            }
            // example: "Jun 10"
            String entereddate = MONTH_NAMES[month - 1] + " " + daytext;
            while (key != null) {
                // datetime looks like "Sat Jun 10 12:06:03 2017", so letters 4 to 9 are "Jun 10"
                String paymentdate = key.datetime.substring(4, 10);
                if (paymentdate.equals(entereddate)) {
                    display_payment(key);
                    found++;
                }
                key = key.next1;
            }
            if (found == 0) {
                System.out.println("Date not found.");
            }
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        pressEnterToContinue();
    }
    
    static void displaydues(String studentid) {
        Payment key = head;
        Payment lastupdated = null;

        while (key != null) {
            if (key.studentid.equals(studentid)) {
                lastupdated = key;
            }
            key = key.next1;
        }

        if (lastupdated == null) {
            System.out.println("Student " + studentid + " not found.");
        } else if (lastupdated.busfees == 0 && lastupdated.libraryfees == 0
                && lastupdated.labfees == 0 && lastupdated.examfees == 0) {
            System.out.println("Student " + studentid + " has no dues.");
        } else {
            System.out.println("Student " + studentid + " has following dues:");
            System.out.println("Busfees: " + lastupdated.busfees
                    + "  Libraryfees: " + lastupdated.libraryfees
                    + "  Labfees: " + lastupdated.labfees
                    + "  Examfees: " + lastupdated.examfees);
        }
    }
    
    static void displayalldues() {
        if (ids_loadstatus == 0) {
            loadidll();
            ids_loadstatus = 1;
        }
        StudentIds tempid = top;
        if (tempid == null) {
            System.out.println("No students found.");
            return;
        }
        while (tempid != null) {
            displaydues(tempid.studentid);
            tempid = tempid.nextstu;
        }
    }
    // =====================================================================
    // [DAY 3]              ADMIN — MARKS MANAGEMENT
    // =====================================================================

    static void marksdetails() {
        System.out.println();
        System.out.println("----------MARKS DETAILS----------");
        System.out.println("\t1. ADD MARKS");
        System.out.println("\t2. DISPLAY MARKS");
        System.out.print("Enter your choice: ");
        int choice = readNumber();
        if (choice == 1) {
            addmarks();
        } else if (choice == 2) {
            displaymarks();
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    static int countbacklogs(Marks1 key1) {
        int backlogs = 0;
        if (key1.sub_1 < 50) backlogs++;
        if (key1.sub_2 < 50) backlogs++;
        if (key1.sub_3 < 50) backlogs++;
        if (key1.sub_4 < 50) backlogs++;
        if (key1.sub_5 < 50) backlogs++;
        if (key1.sub_6 < 50) backlogs++;
        if (key1.lab_1 < 50) backlogs++;
        if (key1.lab_2 < 50) backlogs++;
        return backlogs;
    }
    
    static void addmarks() {
        if (mar_loadstatus == 0) {
            loadmarksLL();
            mar_loadstatus = 1;
        }

        Marks1 m1 = new Marks1();

        System.out.print("Enter Student ID: ");
        m1.studentid = readWord();
        System.out.print("Enter Semester: ");
        m1.sem = readNumber();
        System.out.print("Sub1 Marks: ");
        m1.sub_1 = readNumber();
        System.out.print("Sub2 Marks: ");
        m1.sub_2 = readNumber();
        System.out.print("Sub3 Marks: ");
        m1.sub_3 = readNumber();
        System.out.print("Sub4 Marks: ");
        m1.sub_4 = readNumber();
        System.out.print("Sub5 Marks: ");
        m1.sub_5 = readNumber();
        System.out.print("Sub6 Marks: ");
        m1.sub_6 = readNumber();
        System.out.print("Lab1 Marks: ");
        m1.lab_1 = readNumber();
        System.out.print("Lab2 Marks: ");
        m1.lab_2 = readNumber();

        // copy the data into the file (append mode)
        try {
            PrintWriter fp = new PrintWriter(new FileWriter("marks_details.txt", true));
            fp.println(m1.studentid + " " + m1.sem + " " + m1.sub_1 + " " + m1.sub_2 + " "
                    + m1.sub_3 + " " + m1.sub_4 + " " + m1.sub_5 + " " + m1.sub_6 + " "
                    + m1.lab_1 + " " + m1.lab_2);
            fp.close();
        } catch (IOException e) {
            System.out.println("Error while writing marks_details.txt: " + e.getMessage());
        }

        // add the node at the end of the marks list
        appendmarks(m1);
        System.out.println("Marks added.");
    }
    
    static void displaymarks() {
        if (mar_loadstatus == 0) {
            loadmarksLL();
            mar_loadstatus = 1;
        }

        Marks1 key1 = begin;
        int found = 0;

        System.out.println("----------DISPLAY MARKS DETAILS----------");
        System.out.println("\t1. ID WISE");
        System.out.println("\t2. SEM WISE");
        System.out.print("ENTER YOUR CHOICE: ");
        int choice = readNumber();

        if (choice == 1) {
            System.out.print("Enter student ID: ");
            String studentid = readWord();
            while (key1 != null) {
                if (key1.studentid.equals(studentid)) {
                    display_marks(key1);
                    System.out.println("**No of Backlogs ID " + key1.studentid + " = "
                            + countbacklogs(key1) + "**");
                    System.out.println();
                    found++;
                }
                key1 = key1.next2;
            }
        } else if (choice == 2) {
            System.out.print("Enter semester: ");
            int sem = readNumber();
            while (key1 != null) {
                if (key1.sem == sem) {
                    display_marks(key1);
                    System.out.println();
                    found++;
                }
                key1 = key1.next2;
            }
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        if (found == 0) {
            System.out.println("No marks found.");
        }
        pressEnterToContinue();
    }
    
    static void display_marks(Marks1 key1) {
        System.out.println("ID: " + key1.studentid);
        System.out.println("SEM: " + key1.sem);
        System.out.println("SUB_1: " + key1.sub_1);
        System.out.println("SUB_2: " + key1.sub_2);
        System.out.println("SUB_3: " + key1.sub_3);
        System.out.println("SUB_4: " + key1.sub_4);
        System.out.println("SUB_5: " + key1.sub_5);
        System.out.println("SUB_6: " + key1.sub_6);
        System.out.println("LAB_1: " + key1.lab_1);
        System.out.println("LAB_2: " + key1.lab_2);
    }


    // =====================================================================
    // [DAY 3]              ADMIN — STAFF MANAGEMENT
    // =====================================================================

    static void staffmanagement() {
        int choice;
        do {
            System.out.println();
            System.out.println("----------STAFF MANAGEMENT----------");
            System.out.println("\t1. Add Staff");
            System.out.println("\t2. Make Salary Payment");
            System.out.println("\t3. Display Staff Info");
            System.out.println("\t4. Display Salary Info");
            System.out.println("\t5. Exit");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    addstaff();
                    break;
                case 2:
                    makesalpay();
                    break;
                case 3:
                    displaystaffinfo();
                    break;
                case 4:
                    displaysalinfo();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }
    
    static void addstaff() {
        System.out.print("Enter Name: ");
        String name = readWord();
        System.out.print("Enter Employee ID: ");
        String empid = readWord();
        System.out.print("Enter Branch: ");
        String branch = readWord();
        System.out.print("Enter Designation: ");
        String designation = readWord();
        System.out.print("Enter Salary: ");
        int salary = readNumber();

        try {
            PrintWriter fp = new PrintWriter(new FileWriter("staff.txt", true));
            fp.println(name + " " + empid + " " + branch + " " + designation + " " + salary);
            fp.close();
            System.out.println("Staff added.");
        } catch (IOException e) {
            System.out.println("Error while writing staff.txt: " + e.getMessage());
        }
        pressEnterToContinue();
    }
    
    static void makesalpay() {
        System.out.print("Enter Employee ID: ");
        String empid = readWord();
        System.out.print("Enter Month (mmm): ");
        String month = readWord();
        System.out.print("Enter Basic Salary: ");
        int basicsal = readNumber();
        System.out.print("Enter HRA: ");
        int hra = readNumber();
        System.out.print("Enter TA: ");
        int ta = readNumber();
        System.out.print("Enter PF: ");
        int pf = readNumber();
        System.out.print("Enter Loss of Pay: ");
        int lop = readNumber();

        int creditedsal = basicsal + hra + ta - pf - lop;

        try {
            PrintWriter fp = new PrintWriter(new FileWriter("salinfo.txt", true));
            fp.println(empid + " " + month + " " + basicsal + " " + hra + " " + ta + " "
                    + pf + " " + lop + " " + creditedsal);
            fp.close();
            System.out.println("Salary paid. Credited salary: " + creditedsal);
        } catch (IOException e) {
            System.out.println("Error while writing salinfo.txt: " + e.getMessage());
        }
        pressEnterToContinue();
    }
    
    static void displaysalinfo() {
        System.out.println("1. Id wise");
        System.out.println("2. Month wise");
        System.out.print("Enter your choice: ");
        int choice = readNumber();
        if (choice == 1) {
            idretrieval();
        } else if (choice == 2) {
            monthretrieval();
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    static void printsalaryheading() {
        System.out.println("EmpID  Month  Basic  HRA  TA  PF  LOP  Credited");
    }
    
    static void idretrieval() {
        try {
            Scanner fp = new Scanner(new File("salinfo.txt"));
            System.out.print("Enter Employee ID: ");
            String enteredid = readWord();
            int found = 0;

            while (fp.hasNext()) {
                String empid = fp.next();
                String month = fp.next();
                int basicsal = fp.nextInt();
                int hra = fp.nextInt();
                int ta = fp.nextInt();
                int pf = fp.nextInt();
                int lop = fp.nextInt();
                int creditedsal = fp.nextInt();
                if (empid.equals(enteredid)) {
                    if (found == 0) {
                        printsalaryheading();
                    }
                    System.out.println(empid + "  " + month + "  " + basicsal + "  " + hra + "  "
                            + ta + "  " + pf + "  " + lop + "  " + creditedsal);
                    found++;
                }
            }
            fp.close();
            if (found == 0) {
                System.out.println("No salary payments found for this ID.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No salary payments have been made yet.");
            return;
        }
        pressEnterToContinue();
    }
    
    static void monthretrieval() {
        try {
            Scanner fp = new Scanner(new File("salinfo.txt"));
            int expense = 0;
            System.out.print("Enter Month (mmm): ");
            String enteredmonth = readWord();
            int found = 0;

            while (fp.hasNext()) {
                String empid = fp.next();
                String month = fp.next();
                int basicsal = fp.nextInt();
                int hra = fp.nextInt();
                int ta = fp.nextInt();
                int pf = fp.nextInt();
                int lop = fp.nextInt();
                int creditedsal = fp.nextInt();
                if (month.equalsIgnoreCase(enteredmonth)) {
                    if (found == 0) {
                        printsalaryheading();
                    }
                    System.out.println(empid + "  " + month + "  " + basicsal + "  " + hra + "  "
                            + ta + "  " + pf + "  " + lop + "  " + creditedsal);
                    expense = expense + creditedsal;
                    found++;
                }
            }
            fp.close();
            if (found == 0) {
                System.out.println("No salary payments found for this month.");
            } else {
                System.out.println("Total expense of the month: " + expense);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No salary payments have been made yet.");
            return;
        }
        pressEnterToContinue();
    }
    
    static void displaystaffinfo() {
        System.out.println("1. ID wise");
        System.out.println("2. Designation wise");
        System.out.print("Enter your choice: ");
        int choice = readNumber();
        if (choice == 1) {
            idinfo();
        } else if (choice == 2) {
            desiginfo();
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    static void idinfo() {
        try {
            Scanner fp = new Scanner(new File("staff.txt"));
            System.out.print("Enter Employee ID: ");
            String enteredid = readWord();
            int found = 0;

            while (fp.hasNext()) {
                String name = fp.next();
                String empid = fp.next();
                String branch = fp.next();
                String designation = fp.next();
                int salary = fp.nextInt();
                if (empid.equals(enteredid)) {
                    System.out.println("Name: " + name + "  ID: " + empid + "  Branch: " + branch
                            + "  Designation: " + designation + "  Salary: " + salary);
                    found++;
                }
            }
            fp.close();
            if (found == 0) {
                System.out.println("No staff found with this ID.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No staff have been added yet.");
            return;
        }
        pressEnterToContinue();
    }
    
    static void desiginfo() {
        try {
            Scanner fp = new Scanner(new File("staff.txt"));
            System.out.print("Enter Employee Designation: ");
            String entereddesignation = readWord();
            int found = 0;

            while (fp.hasNext()) {
                String name = fp.next();
                String empid = fp.next();
                String branch = fp.next();
                String designation = fp.next();
                int salary = fp.nextInt();
                if (designation.equalsIgnoreCase(entereddesignation)) {
                    System.out.println("Name: " + name + "  ID: " + empid + "  Branch: " + branch
                            + "  Designation: " + designation + "  Salary: " + salary);
                    found++;
                }
            }
            fp.close();
            if (found == 0) {
                System.out.println("No staff found with this designation.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No staff have been added yet.");
            return;
        }
        pressEnterToContinue();
    }


    // =====================================================================
    // [DAY 3]                     STUDENT MODULE
    // =====================================================================

    static void studentlogin() {
        System.out.print("Enter ID: ");
        String enteredid = readWord();
        System.out.print("Enter password: ");
        String enteredpassword = readWord();

        try {
            Scanner fp = new Scanner(new File("details.txt"));
            while (fp.hasNext()) {
                String name = fp.next();
                String sid = fp.next();
                String branch = fp.next();
                String password = fp.next();
                String cont = fp.next();
                int year = fp.nextInt();
                if (sid.equals(enteredid)) {
                    fp.close();
                    if (password.equals(enteredpassword)) {
                        hellostudent(sid);
                    } else {
                        System.out.println("Incorrect password.");
                    }
                    return;
                }
            }
            fp.close();
            System.out.println("Student does not exist.");
        } catch (FileNotFoundException e) {
            System.out.println("Student does not exist.");
        }
    }


    static void hellostudent(String studentid) {
        int choice;
        do {
            System.out.println();
            System.out.println("-------------Student Module-------------");
            System.out.println("\t1. View Marks");
            System.out.println("\t2. View Payments");
            System.out.println("\t3. Exit");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    viewmymarks(studentid);
                    break;
                case 2:
                    viewmypayments(studentid);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
    

    static void viewmymarks(String studentid) {
        if (mar_loadstatus == 0) {
            loadmarksLL();
            mar_loadstatus = 1;
        }

        Marks1 mey = begin;
        int found = 0;
        while (mey != null) {
            if (mey.studentid.equals(studentid)) {
                System.out.println("Sem:" + mey.sem + " Sub1:" + mey.sub_1 + " Sub2:" + mey.sub_2
                        + " Sub3:" + mey.sub_3 + " Sub4:" + mey.sub_4 + " Sub5:" + mey.sub_5
                        + " Sub6:" + mey.sub_6 + " Lab1:" + mey.lab_1 + " Lab2:" + mey.lab_2);
                System.out.println("**No of Backlogs ID " + studentid + " = " + countbacklogs(mey) + "**");
                System.out.println();
                found++;
            }
            mey = mey.next2;
        }
        if (found == 0) {
            System.out.println("No marks entered.");
        }
        pressEnterToContinue();
    }
    
    static void viewmypayments(String studentid) {
        if (pay_loadstatus == 0) {
            loadpaymentLL();
            pay_loadstatus = 1;
        }

        Payment key = head;
        int found = 0;
        while (key != null) {
            if (key.studentid.equals(studentid)) {
                display_payment(key);
                found++;
            }
            key = key.next1;
        }
        if (found == 0) {
            System.out.println("No payments.");
        }
        pressEnterToContinue();
    }


    // =====================================================================
    // [DAY 4]                      STAFF MODULE
    // =====================================================================

    static void stafflogin() {
        System.out.print("Enter ID: ");
        String enteredid = readWord();
        System.out.print("Enter Password: ");
        String enteredpassword = readWord();

        try {
            Scanner fp = new Scanner(new File("staff.txt"));
            while (fp.hasNext()) {
                String ename = fp.next();
                String empid = fp.next();
                String ebranch = fp.next();
                String edesig = fp.next();
                int sal = fp.nextInt();
                if (empid.equals(enteredid)) {
                    fp.close();
                    // the staff password is the same as the staff id
                    if (enteredpassword.equals(empid)) {
                        hellostaff(empid);
                    } else {
                        System.out.println("Incorrect password.");
                    }
                    return;
                }
            }
            fp.close();
            System.out.println("Staff does not exist.");
        } catch (FileNotFoundException e) {
            System.out.println("Staff does not exist.");
        }
    }


    static void hellostaff(String employeeid) {
        int choice;
        do {
            System.out.println();
            System.out.println("----------HELLO STAFF----------");
            System.out.println("\t1. View my Salary Payments");
            System.out.println("\t2. View my details");
            System.out.println("\t3. Exit");
            System.out.print("Enter your choice: ");
            choice = readNumber();
            switch (choice) {
                case 1:
                    viewmysal(employeeid);
                    break;
                case 2:
                    viewmydetails(employeeid);
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
    
    static void viewmysal(String employeeid) {
        int found = 0;
        try {
            Scanner fp = new Scanner(new File("salinfo.txt"));
            while (fp.hasNext()) {
                String emplid = fp.next();
                String month = fp.next();
                int basicsalary = fp.nextInt();
                int hra = fp.nextInt();
                int ta = fp.nextInt();
                int pf = fp.nextInt();
                int lossofpay = fp.nextInt();
                int totalsalary = fp.nextInt();
                if (emplid.equals(employeeid)) {
                    System.out.println("Month: " + month + "  Basic: " + basicsalary + "  HRA: " + hra
                            + "  TA: " + ta + "  PF: " + pf + "  Loss of Pay: " + lossofpay
                            + "  Total: " + totalsalary);
                    found++;
                }
            }
            fp.close();
        } catch (FileNotFoundException e) {
            found = 0;
        }
        if (found == 0) {
            System.out.println("No salary payments done.");
        }
        pressEnterToContinue();
    }
    
    static void viewmydetails(String employeeid) {
        try {
            Scanner fp = new Scanner(new File("staff.txt"));
            while (fp.hasNext()) {
                String ename = fp.next();
                String empid = fp.next();
                String ebranch = fp.next();
                String edesig = fp.next();
                int sal = fp.nextInt();
                if (empid.equals(employeeid)) {
                    System.out.println("Name: " + ename + "  ID: " + empid + "  Branch: " + ebranch
                            + "  Designation: " + edesig + "  Salary: " + sal);
                }
            }
            fp.close();
        } catch (FileNotFoundException e) {
            System.out.println("Staff details not found.");
        }
        pressEnterToContinue();
    }

    
    // =====================================================================
    // [DAY 5]         POLISH, TEST HARNESS & SUBMISSION NOTES
    // =====================================================================
    // - Verify empty/missing .txt files without crashes
    // - Check invalid inputs (negative fees, marks outside 0-100, duplicate IDs)
    // - Add README.md noting Java port differences vs. documentation.txt
    // - Commit & tag v1.0-submission
}
