import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

import Entities.Employee;



public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many employees will be registered?");
        int n = sc.nextInt();

        List<Employee> list = new ArrayList<>();


        for (int i = 0; i < n; i++){
            System.out.println("Employee #" + (i+1) + ":");
            System.out.print("Id: ");
            Integer id = sc.nextInt();
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            Double salary = sc.nextDouble();

            Employee empo = new Employee();
            empo.setId(id);
            empo.setName(name);
            empo.setSalary(salary);

            list.add(empo);
        }
        System.out.print("Enter the employee id that will have salary increase : ");
        int idSearch = sc.nextInt();
        List <Employee> resultList = list.stream().filter(x -> x.getId() == idSearch).toList();
        if (resultList == null || resultList.size() == 0){
            System.out.println("This id does not exist!");
        } else {
            System.out.print("Enter the percentage: ");
            double percentage = sc.nextDouble();
            resultList.get(0).increaseSalary(percentage);
        }
        System.out.println();
        System.out.println("List of employees:");
        for (Employee obj : list){
            System.out.println(obj.getId() + ", " + obj.getName() + ", " + String.format("%.2f", obj.getSalary()));
        }
    }
}

