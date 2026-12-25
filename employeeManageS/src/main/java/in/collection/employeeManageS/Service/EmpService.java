package in.collection.employeeManageS.Service;

import in.collection.employeeManageS.Entity.Employee;
import in.collection.employeeManageS.Repository.EmpRepository;
import org.springframework.stereotype.Service;

@Service
public class EmpService {
    private EmpRepository empRepository;

    public EmpService(EmpRepository empRepository)
    {
        this.empRepository = empRepository;
    }

    public Employee createEmp(Employee empReq)
    {
        Employee empResp = EmpRepository.save(empReq);

        return  empResp;
    }
    
}
