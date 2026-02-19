public abstract class Company {

    public void createSoftware() {
        Employee[] employees = getEmployees();

        for (Employee e : employees) {
            e.doWork();
        }
    }

    protected abstract Employee[] getEmployees();
}

