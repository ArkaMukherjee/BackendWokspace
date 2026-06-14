package com.company.builder.pattern;

public class Employee {

    private Long employeeId;
    private String employeeName;
    private String address;

    public Employee(EmployeeBuilder employeeBuilder) {
        this.employeeId = employeeBuilder.employeeId;
        this.employeeName = employeeBuilder.employeeName;
        this.address = employeeBuilder.address;
    }

    public static class EmployeeBuilder {
        private Long employeeId;
        private String employeeName;
        private String address;

        public EmployeeBuilder() {

        }

        public EmployeeBuilder id(Long id) {
            this.employeeId = id;
            return this;
        }

        public EmployeeBuilder employeeName(String name) {
            this.employeeName = name;
            return this;
        }

        public EmployeeBuilder address(String name) {
            this.address = name;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
