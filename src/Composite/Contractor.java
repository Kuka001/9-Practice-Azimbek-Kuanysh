package Composite;

public class Contractor extends OrganizationComponent {
    private double fixedPayment;

    public Contractor(String name, double fixedPayment) {
        super(name);
        this.fixedPayment = fixedPayment;
    }

    @Override
    public void display() {
        System.out.println("Контактор: " + getName() + ", Оплата: " + fixedPayment);
    }

    @Override
    public double getBudget() {
        return 0;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }
}