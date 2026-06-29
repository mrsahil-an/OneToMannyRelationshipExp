package in.belenits.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EmployeeRequest {

    private String name;

    private String gender;

    private Double salary;

    private List<AddressRequest> addresses;
}