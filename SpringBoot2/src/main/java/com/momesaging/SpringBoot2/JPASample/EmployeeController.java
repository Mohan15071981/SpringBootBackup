package com.momesaging.SpringBoot2.JPASample;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/employees")
public class EmployeeController {
private final EmployeeService employeeService;

    @Autowired
    EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    /**brezza car fronx car
     *
     * POST 'http://localhost:8080/employees/save' \
     *   --header 'Content-Type: application/json' \
     *   --body '{
     *   "name": "Ravi",
     *   "email": "ravi@gmail.com",
     *   "salary": 52000,
     *   "department": "Math"
     * }'
     **/
    @PostMapping("/save")
    public Employee save(@RequestBody Employee employee)
    {
        return employeeService.save(employee);
    }
    /**
    * 'http://localhost:8080/employees/getall'
    **/
    @GetMapping("/getall")
    public List<Employee> getAll() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/id/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getEmployee(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        employeeService.delete(id);
        return "Employee Deleted";
    }
    @GetMapping("/department/{department}")
    public List<Employee> getEmployeesByDepartment(
            @PathVariable String department) {
        return employeeService.getEmployeesByDepartment(department);
    }
    //http://localhost:8080/employees/search?department=xxx&salary=xxx
    @GetMapping("/search")
    public List<Employee> searchEmployees(
            @RequestParam String department,
            @RequestParam double salary) {
        System.out.println("/employees/search/");
        return employeeService.findEmployees(department, salary);
    }
}
