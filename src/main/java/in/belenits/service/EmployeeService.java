package in.belenits.service;

import in.belenits.dto.EmployeeRequest;
import in.belenits.dto.EmployeeResponse;

public interface EmployeeService {

    EmployeeResponse saveEmployee(EmployeeRequest employeeRequest);

    EmployeeResponse getEmployee(Long id);
}
