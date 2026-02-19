public class GameDevCompany extends Company {

    @Override
    protected Employee[] getEmployees() {
        return new Employee[] {
            new Designer(),
            new Programmer()
        };
    }
}
