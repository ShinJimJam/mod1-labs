package lab8b;

public class Program {

    public static void main(String[] args) {
        Manager manager = new Manager("Sarah", "Engineering Manager");

        Employee employee1 = new Employee("James", "Software Developer");
        manager.addEmployee(employee1);

        Employee employee2 = new Employee("Alex", "QA Engineer");
        manager.addEmployee(employee2);

        SkilledWorker worker = new SkilledWorker("Chris", "Senior Developer");

        worker.addSkill("Java");
        worker.addSkill("SQL");
        worker.addSkill("React");

        manager.addEmployee(worker);

        System.out.println(manager.getInfo());
    }
}
