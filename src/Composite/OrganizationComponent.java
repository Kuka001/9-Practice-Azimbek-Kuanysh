package Composite;

public abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void add(OrganizationComponent organizationComponent) {
        throw new UnsupportedOperationException();
    }

    public OrganizationComponent getChild(int i) {
        throw new UnsupportedOperationException();
    }

    public abstract void display();
    public abstract double getBudget();
    public abstract int getEmployeeCount();

    public void changeSalary(String employeeName, double newSalary) {
        throw new UnsupportedOperationException();
    }

    public OrganizationComponent findEmployee(String employeeName) {
        if (this.name.equals(employeeName)) {
            return this;
        }
        return null;
    }

    public void displayAllEmployees() {
        throw new UnsupportedOperationException();
    }
}