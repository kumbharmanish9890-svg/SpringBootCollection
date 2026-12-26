package in.collection.employeeManageS.Repository;

import in.collection.employeeManageS.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Component;


@Repository
public interface EmpRepository extends JpaRepository<Employee,Long> {

}
