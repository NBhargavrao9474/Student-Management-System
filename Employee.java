class Employee {
long empId;
String empName;
double salary;
void displayEmployeeDetails(){
    System.out.println("EMPLOYEE ID: " + empId);
 System.out.println("EMPLOYEE NAME: " + empName);
System.out.println("EMPLOYEE SALARY: "+ salary);
}
}
class Manager extends Employee{
    String department;
    double bonus;

    double calculateTotalSalary(){
        return salary+bonus;
    }
        public static void main(String[] args){
        Manager m1 = new Manager();
        m1.empId=015426662;
        m1.empName="Tarun";
        m1.salary=26500.789;
        m1.department="R&D";
        m1.bonus=6000;
        Manager m2 = new Manager();
        m2.empId=01637763;
        m2.empName="Pradhan";
        m2.salary=28000.500;
        m2.department="ON-FIELD";
        m2.bonus=8000;
        m1.displayEmployeeDetails();
        System.out.println("SALARY OF TARUN IS: "+ m1.calculateTotalSalary());
        m2.displayEmployeeDetails();
        System.out.println("SALARY OF PRADHAN IS: " + m2.calculateTotalSalary());
        }
    }


