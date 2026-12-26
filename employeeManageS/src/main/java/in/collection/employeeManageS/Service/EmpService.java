package in.collection.employeeManageS.Service;

import in.collection.employeeManageS.Entity.Employee;
import in.collection.employeeManageS.Repository.EmpRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpService {
    private EmpRepository empRepository;

    public EmpService(EmpRepository empRepository)
    {
        this.empRepository = empRepository;
    }

    public Employee createEmp(Employee empReq)
    {
        Employee empResp = empRepository.save(empReq);

        return  empResp;
    }

    public Employee getEmployee(Long id)
    {
        Optional<Employee> EmpResp = empRepository.findById(id);

        if(EmpResp.isPresent())
        {
            return EmpResp.get();
        }

        return null;
    }

    public List<Employee> getAllEmployee()
    {
        List<Employee>  EmpList = empRepository.findAll();

        return EmpList;
    }

    public Employee updateEmployee(Long id,Employee EmpReq)
    {
        Optional<Employee> existingEmployee = empRepository.findById(id);

        if(existingEmployee.isEmpty())
        {
            return null;
        }

        Employee employeeToSave = existingEmployee.get();

        return empRepository.save(employeeToSave);
    }

    public Boolean deleteEmp(Long id)
    {
        Boolean isEmployee = empRepository.existsById(id);

        if(!isEmployee)
        {
               return false;
        }

        empRepository.deleteById(id);
        return  true;
    }
}
