package in.belenits.service.impl;

import in.belenits.dto.AddressRequest;
import in.belenits.dto.AddressResponse;
import in.belenits.dto.EmployeeRequest;
import in.belenits.dto.EmployeeResponse;
import in.belenits.model.Address;
import in.belenits.model.Employee;
import in.belenits.rempository.EmployeeRepository;
import in.belenits.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponse saveEmployee(EmployeeRequest employeeRequest) {

        Employee employee = mapToEntity(employeeRequest);

        Employee savedEmployee = employeeRepository.save(employee);

        return mapToResponse(savedEmployee);
    }

    @Override
    public EmployeeResponse getEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id : " + id));

        return mapToResponse(employee);
    }


    // Entity Mapper
    private Employee mapToEntity(EmployeeRequest request) {

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setGender(request.getGender());
        employee.setSalary(request.getSalary());

        List<Address> addresses = request.getAddresses()
                .stream()
                .map(addressRequest -> {

                    Address address = new Address();

                    address.setCity(addressRequest.getCity());
                    address.setState(addressRequest.getState());
                    address.setAddressType(addressRequest.getAddressType());

                    address.setEmployee(employee);

                    return address;

                }).collect(Collectors.toList());

        employee.setAddresses(addresses);

        return employee;
    }

    // Response Mapper
    private EmployeeResponse mapToResponse(Employee employee) {

        EmployeeResponse response = new EmployeeResponse();

        response.setName(employee.getName());
        response.setGender(employee.getGender());
        response.setSalary(employee.getSalary());

        List<AddressResponse> addressResponses = employee.getAddresses()
                .stream()
                .map(this::mapAddressResponse)
                .collect(Collectors.toList());

        response.setAddressResponses(addressResponses);

        return response;
    }

    private AddressResponse mapAddressResponse(Address address) {

        AddressResponse response = new AddressResponse();

        response.setCity(address.getCity());
        response.setState(address.getState());
        response.setAddressType(address.getAddressType());

        return response;
    }
}