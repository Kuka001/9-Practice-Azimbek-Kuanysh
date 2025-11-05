package Composite;

import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent organizationComponent) {
        components.add(organizationComponent);
    }

    @Override
    public OrganizationComponent getChild(int i) {
        return components.get(i);
    }

    @Override
    public void display() {
        System.out.println("Отдел: " + getName());
        for (OrganizationComponent component : components) {
            component.display();
        }
    }

    @Override
    public double getBudget() {
        double totalBudget = 0;
        for (OrganizationComponent component : components) {
            totalBudget += component.getBudget();
        }
        return totalBudget;
    }

    @Override
    public int getEmployeeCount() {
        int totalEmployees = 0;
        for (OrganizationComponent component : components) {
            totalEmployees += component.getEmployeeCount();
        }
        return totalEmployees;
    }

    @Override
    public void changeSalary(String employeeName, double newSalary) {
        for(OrganizationComponent component : components) {
            component.changeSalary(employeeName, newSalary);
        }
    }

    @Override
    public OrganizationComponent findEmployee(String employeeName) {
        for (OrganizationComponent component : components) {
            OrganizationComponent found = component.findEmployee(employeeName);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    @Override
    public void displayAllEmployees() {
        System.out.println("Сотрудники отдела " + getName() + " и его подотделов:");
        for(OrganizationComponent component : components) {
            component.displayAllEmployees();
        }
    }
}