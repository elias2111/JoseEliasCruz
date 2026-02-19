public class OutsourcingCompany extends Company {

    @Override
    protected Employee[] getEmployees() {
        return new Employee[] {
            new Programmer(),
            new Tester()
        };
    }
}
