package Composite;

public class Main {
    public static void main(String[] args) {
        Department company = new Department("ООО 'ТехноИнновации'");

        Department itDepartment = new Department("IT отдел");
        Department hrDepartment = new Department("Отдел кадров");
        Department developmentDepartment = new Department("Отдел разработки");

        company.add(itDepartment);
        company.add(hrDepartment);

        itDepartment.add(new Employee("Иван Иванов", "Системный администратор", 90000));
        itDepartment.add(new Employee("Петр Петров", "Специалист по поддержке", 75000));

        itDepartment.add(developmentDepartment);

        developmentDepartment.add(new Employee("Анна Сидорова", "Java разработчик", 120000));
        developmentDepartment.add(new Employee("Сергей Сергеев", "Frontend разработчик", 110000));

        hrDepartment.add(new Employee("Елена Смирнова", "Рекрутер", 80000));

        System.out.println("--- Структура компании ---");
        company.display();

        System.out.println("\nОбщий бюджет IT отдела: " + itDepartment.getBudget());
        System.out.println("Общее количество сотрудников в IT отделе: " + itDepartment.getEmployeeCount());
        System.out.println("\nОбщий бюджет компании: " + company.getBudget());
        System.out.println("Общее количество сотрудников в компании: " + company.getEmployeeCount());

        System.out.println("\n1. Изменение зарплаты и пересчет бюджета:");
        company.changeSalary("Анна Сидорова", 130000);
        System.out.println("Новый бюджет отдела разработки: " + developmentDepartment.getBudget());
        System.out.println("Новый бюджет компании: " + company.getBudget());

        System.out.println("\n2. Поиск сотрудника:");
        OrganizationComponent foundEmployee = company.findEmployee("Петр Петров");
        if (foundEmployee != null) {
            System.out.println("Найден сотрудник:");
            foundEmployee.display();
        } else {
            System.out.println("Сотрудник не найден.");
        }

        System.out.println("\n3. Поддержка контракторов:");
        hrDepartment.add(new Contractor("Временный Рекрутер", 50000));
        System.out.println("Новый бюджет отдела кадров (не должен измениться): " + hrDepartment.getBudget());
        hrDepartment.display();


        System.out.println("\n4. Отображение всех сотрудников IT отдела и его подотделов:");
        itDepartment.displayAllEmployees();
    }
}