package in.collection.employeeManageS.Controller;

import in.collection.employeeManageS.Entity.Employee;
import in.collection.employeeManageS.Service.EmpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/employee")
public class EmpController {

    public EmpService empService;

    public EmpController(EmpService empService) {
        this.empService = empService;
    }

    @PostMapping("/create")
    public ResponseEntity<Employee> createEmp(@RequestBody Employee employee) {
        Employee createEmp = empService.createEmp(employee);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createEmp);
    }

    @GetMapping("/get")
    public ResponseEntity<Employee> getEmployee(@RequestParam Long id) {
        Employee EmpResp = empService.getEmployee(id);

        if (EmpResp == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(EmpResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Employee>> getAllEmployee() {
        List<Employee> EmpList = empService.getAllEmployee();

        if (EmpList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(EmpList);
    }

    @PutMapping("/update")
    public ResponseEntity<Employee> updateEmployee(@RequestParam Long id,
                                                   @RequestParam Employee EmpReq)
    {
        Employee EmpResp = empService.updateEmployee(id,EmpReq);

        if(EmpResp == null)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(EmpResp);

    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteEmployee(@RequestParam Long id)
    {
        Boolean isDeleted = empService.deleteEmp(id);

        if(!isDeleted)
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Delete");
    }
}