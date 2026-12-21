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
        System.out.println("[TODO Day 2: adminlogin]");
    }

    static void helloadmin(String adminname) {
        System.out.println("[TODO Day 2: helloadmin]");
    }

    // =====================================================================
    // [DAY 2]             ADMIN — STUDENT MANAGEMENT
    // =====================================================================

    static void studentmanagement() { /* Day 2 */ }
    static void addstudent() { /* Day 2 */ }
    static void modifydata() { /* Day 2 */ }
    static void deletestudent() { /* Day 2 */ }
    static void saveandexit() { /* Day 2 */ }
    static void updaterecords() { /* Day 2 */ }
    static void displaystudentdetails() { /* Day 2 */ }
    static void searchstudent() { /* Day 2 */ }
    static void display_node(Node key) { /* Day 2 */ }

    // =====================================================================
    // [DAY 2]               ADMIN — FEE MANAGEMENT
    // =====================================================================

    static void feemanagement() { /* Day 2 */ }
    static void display_payment(Payment key) { /* Day 2 */ }
    static void makepayment() { /* Day 2 */ }
    static void viewhistory() { /* Day 2 */ }
    static void displaydues(String studentid) { /* Day 2 */ }
    static void displayalldues() { /* Day 2 */ }

    // =====================================================================
    // [DAY 3]              ADMIN — MARKS MANAGEMENT
    // =====================================================================

    static void marksdetails() { /* Day 3 */ }
    static int countbacklogs(Marks1 key1) { return 0; /* Day 3 */ }
    static void addmarks() { /* Day 3 */ }
    static void displaymarks() { /* Day 3 */ }
    static void display_marks(Marks1 key1) { /* Day 3 */ }

    // =====================================================================
    // [DAY 3]              ADMIN — STAFF MANAGEMENT
    // =====================================================================

    static void staffmanagement() { /* Day 3 */ }
    static void addstaff() { /* Day 3 */ }
    static void makesalpay() { /* Day 3 */ }
    static void displaysalinfo() { /* Day 3 */ }
    static void printsalaryheading() { /* Day 3 */ }
    static void idretrieval() { /* Day 3 */ }
    static void monthretrieval() { /* Day 3 */ }
    static void displaystaffinfo() { /* Day 3 */ }
    static void idinfo() { /* Day 3 */ }
    static void desiginfo() { /* Day 3 */ }

    // =====================================================================
    // [DAY 3]                     STUDENT MODULE
    // =====================================================================

    static void studentlogin() {
        System.out.println("[TODO Day 3: studentlogin]");
    }

    static void hellostudent(String studentid) { /* Day 3 */ }
    static void viewmymarks(String studentid) { /* Day 3 */ }
    static void viewmypayments(String studentid) { /* Day 3 */ }

    // =====================================================================
    // [DAY 4]                      STAFF MODULE
    // =====================================================================

    static void stafflogin() {
        System.out.println("[TODO Day 4: stafflogin]");
    }

    static void hellostaff(String employeeid) { /* Day 4 */ }
    static void viewmysal(String employeeid) { /* Day 4 */ }
    static void viewmydetails(String employeeid) { /* Day 4 */ }

    // =====================================================================
    // [DAY 5]         POLISH, TEST HARNESS & SUBMISSION NOTES
    // =====================================================================
    // - Verify empty/missing .txt files without crashes
    // - Check invalid inputs (negative fees, marks outside 0-100, duplicate IDs)
    // - Add README.md noting Java port differences vs. documentation.txt
    // - Commit & tag v1.0-submission
}
