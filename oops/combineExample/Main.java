package combineExample;

public class Main {

    interface payable {
        double calculatePay();
    }

    abstract static class Employee implements payable{
        final String name;
        protected double baseSalary;

        Employee(String name,double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        public String getName() {
            return this.name;
        }

    }

    static class Developer extends Employee{
        final double projectBouns;

        Developer(String name, double baseSalary, double projectBouns){
            super(name, baseSalary);
            this.projectBouns = projectBouns;
        }

        @Override
        public double calculatePay() {
            return baseSalary + projectBouns;
        }
    }

    static class Intern extends Employee{
        public Intern(String name, double baseSalary){
            super(name, baseSalary);
        }

        @Override
        public double calculatePay() {
            return baseSalary * 0.5;
        }
    }

    public static void main(String[] args) {
        Developer D1 = new Developer("udit", 30000, 10000);
        Intern I1 = new Intern("priya", 30000);

        System.out.println(D1.name + " salary is " + D1.calculatePay());
        System.out.println(I1.name + " salary is " + I1.calculatePay());
    }
}
