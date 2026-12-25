package in.collection.employeeManageS.Controller;

import in.collection.employeeManageS.Entity.Employee;
import in.collection.employeeManageS.Service.EmpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/employee")
public class EmpController {

    public EmpService empService;

    public EmpController(EmpService empService)
    {
        this.empService = empService;
    }

    @PostMapping("/create")
    public ResponseEntity<Employee> createEmp(@RequestBody Employee employee)
    {
        Employee createEmp = EmpService.createEmp(employee);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createEmp);
    }
}
