import java.util.List;

/**
 * Main — demonstrate your Employee Management System.
 *
 * YOUR TASKS:
 *   Part C — Create Manager and Intern objects, demonstrate polymorphism
 *   Part D — Add try/catch blocks for exception handling
 *
 * This file should compile and run, printing output that proves
 * all your code works correctly.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== PART A: Salary Utilities ===");
        // TODO: Test all 4 SalaryUtils methods and print results
        // Example:

          System.out.println("Annual salary: " + SalaryUtils.calculateAnnualSalary(3000));
          System.out.println("Tax on 25000: " + SalaryUtils.calculateTax(25000));
          System.out.println("Net salary: " + SalaryUtils.calculateNetSalary(25000));
          System.out.println("After 10% raise: " + SalaryUtils.applyRaise(3000, 10));


        System.out.println("\n=== PART B: Employee Manager ===");
        // TODO: Create an EmployeeManager
        // TODO: Create and add at least 3 employees to it
        // TODO: Demonstrate findById (found + not found)
        // TODO: Demonstrate getEmployeesByDepartment

        EmployeeManager manager = new EmployeeManager();
        Employee emp1 = new Employee(1, "Mohamed", "IT", 2500);
        Employee emp2 = new Employee(2, "Ahmed", "HR", 2800);
        Employee emp3 = new Employee(3, "Youssef", "IT", 3000);

        manager.addEmployee(emp1);
        manager.addEmployee(emp2);
        manager.addEmployee(emp3);

        System.out.println("find by id (2): " + manager.findById(2));
        System.out.println("find by id (3): " + manager.findById(3));
        System.out.println("find by id (4): " + manager.findById(4));

        List<Employee> itEmployees = manager.getEmployeesByDepartment("IT");
        System.out.println("Find by department - IT Employees:");
        for (Employee emp : itEmployees) {
            System.out.println(emp);
        }


        System.out.println("\n=== PART C: Inheritance & Polymorphism ===");
        // TODO: Create at least 1 Manager and 1 Intern
        // TODO: Add all employees (Employee, Manager, Intern) to the manager
        // TODO: Loop through getAllEmployees() and call getBonus() on each
        //       Print: "<name> bonus: <amount>" for each one
        //       This demonstrates polymorphism — same method call, different behavior

        Employee emp4 = new Employee(4, "Ali", "IT", 3000);
        Manager mgr = new Manager(5, "Jafar", "IT", 10000, 8);
        Intern intern = new Intern(6, "Sarah", "Marketing", 1200, "UoB");


        manager.addEmployee(emp4);
        manager.addEmployee(mgr);
        manager.addEmployee(intern);

        List<Employee> allEmployees = manager.getAllEmployees();
        for (Employee emp : allEmployees) {
            System.out.println(emp.getName() + " bonus: " + emp.getBonus());
        }


        System.out.println("\n=== PART D: Exception Handling ===");
        // TODO: Use try/catch to demonstrate:
        //   1. Trying to remove an employee that doesn't exist
        //   2. Trying to promote an employee that's already a Manager
        //   3. Trying to create an Employee with invalid data (negative salary)
        // Each try/catch should print the error message gracefully

        try {
            manager.removeEmployee(10); 
                    } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            manager.promoteToManager(5,10 ); 
        }catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            Employee invalidEmp = new Employee(7, "ahmed" , "HR", -555);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage()); 
        }



    }
}
