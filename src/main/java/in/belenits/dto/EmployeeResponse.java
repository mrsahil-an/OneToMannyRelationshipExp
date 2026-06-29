package in.belenits.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class EmployeeResponse {

    private String name;

    private String gender;

    private Double salary;

    List<AddressResponse> addressResponses;
}
