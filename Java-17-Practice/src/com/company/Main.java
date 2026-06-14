package com.company;

import com.company.builder.pattern.Employee;

import static java.lang.String.format;

record Human(String name, String profession) {
};

//sealed class must have sub class
sealed class A permits C, B {

}

// Add sealed , non-sealed or final modifier before sub class
final class B extends A {

}

non-sealed class C extends A {
}

sealed interface E permits D {
}

sealed interface D extends E {

}

final class F implements D {

}

class SwitchCase {
    public static void getId(String name) {


        String result = switch (name) {
            case "A" ->// {System.out.println("It's A");
                    "It's A";


            case "B" ->  //System.out.println("It's B");
                    "It's B";

            default -> "It's default value";
        };
        System.out.println(result);

    }

}

public class Main {

    public static void main(String[] args) {


        SwitchCase.getId("A");
//        Employee employee = new Employee.EmployeeBuilder().id(1L).employeeName("Arka").build();
//
//        System.out.println(employee.toString());
//
//        String text = """
//                {
//                "name": "Arka",
//                "age": 33,
//                "Role": "Senior Developer"
//                }
//                """;
//        // write your code here
//        Human h = new Human("Abhishek", "Manager");
//        Human g = new Human("Monta", "Developer");
//
//        System.out.println(format("ROle of %s is %s", h.name(), h.profession()));
//        System.out.println(text);
    }
}

