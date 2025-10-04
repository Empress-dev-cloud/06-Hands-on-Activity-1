package Inhe;

import java.util.Scanner;

public class CollegeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
    System.out.print("Press E for Employee, F for Faculty, or S for Student: ");
        char choice = sc.next().toUpperCase().charAt(0);
        sc.nextLine(); 

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();

        switch (choice) {
            case 'E':
                Employee emp = new Employee();
                emp.setName(name);
                emp.setContactNum(contact);

                System.out.print("Enter monthly salary: ");
                emp.setSalary(sc.nextDouble());
                sc.nextLine();

                System.out.print("Enter department: ");
                emp.setDepartment(sc.nextLine());

                System.out.println("\n--- Employee Information ---");
                System.out.println("Name: " + emp.getName());
                System.out.println("Contact Number: " + emp.getContactNum());
                System.out.println("Salary: " + emp.getSalary());
                System.out.println("Department: " + emp.getDepartment());
                break;

            case 'F':
                Faculty fac = new Faculty();
                fac.setName(name);
                fac.setContactNum(contact);

                System.out.print("Enter monthly salary: ");
                fac.setSalary(sc.nextDouble());
                sc.nextLine();

                System.out.print("Enter department: ");
                fac.setDepartment(sc.nextLine());

                System.out.print("Is the faculty regular/tenured? (Y/N): ");
                char reg = sc.next().toUpperCase().charAt(0);
                fac.setStatus(reg == 'Y');

                System.out.println("\n--- Faculty Information ---");
                System.out.println("Name: " + fac.getName());
                System.out.println("Contact Number: " + fac.getContactNum());
                System.out.println("Salary: " + fac.getSalary());
                System.out.println("Department: " + fac.getDepartment());
                System.out.println("Status: " + (fac.isRegular() ? "Regular/Tenured" : "Not Regular"));
                break;

            case 'S':
                Students stu = new Students();
                stu.setName(name);
                stu.setContactNum(contact);

                System.out.print("Enter program (e.g. BSIT, BSTM): ");
                stu.setProgram(sc.nextLine());

                System.out.print("Enter year level (1-4): ");
                stu.setYearLevel(sc.nextInt());

                System.out.println("\n--- Student Information ---");
                System.out.println("Name: " + stu.getName());
                System.out.println("Contact Number: " + stu.getContactNum());
                System.out.println("Program: " + stu.getProgram());
                System.out.println("Year Level: " + stu.getYearLevel());
                break;

            default:
                System.out.println("Invalid choice!");
        }sc.close();
   }
}