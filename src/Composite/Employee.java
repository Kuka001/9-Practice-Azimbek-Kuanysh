package Composite;

public class Employee extends OrganizationComponent {
    private String position;
    private double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void display() {
        System.out.println("Сотрудник: " + getName() + ", Должность: " + position + ", Зарплата: " + salary);
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public void changeSalary(String employeeName, double newSalary) {
        if (getName().equals(employeeName)) {
            System.out.println("Изменение зарплаты для " + getName() + " с " + this.salary + " на " + newSalary);
            setSalary(newSalary);
        }
    }

    @Override
    public void displayAllEmployees() {
        display();
    }
}