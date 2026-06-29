package in.belenits.controller;

import in.belenits.dto.EmployeeRequest;
import in.belenits.dto.EmployeeResponse;
import in.belenits.response.ApiResponse;
import in.belenits.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponse>> saveEmployee(
            @RequestBody EmployeeRequest employeeRequest) {

        EmployeeResponse employeeResponse = employeeService.saveEmployee(employeeRequest);

        ApiResponse<EmployeeResponse> response = new ApiResponse<>();
        response.setStatus(HttpStatus.CREATED.value());
        response.setMessage("Employee created successfully.");
        response.setData(employeeResponse);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponse>> getEmployee(
            @PathVariable Long id) {

        EmployeeResponse employeeResponse = employeeService.getEmployee(id);

        ApiResponse<EmployeeResponse> response = new ApiResponse<>();
        response.setStatus(HttpStatus.OK.value());
        response.setMessage("Employee fetched successfully.");
        response.setData(employeeResponse);

        return ResponseEntity.ok(response);
    }
}