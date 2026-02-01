package springboot.employee.crud.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import springboot.employee.crud.dto.EmployeeDTO;
import springboot.employee.crud.entity.Employee;
import springboot.employee.crud.mapper.EmployeeMapper;

@Service
public class EmployeeService {

    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    public List<EmployeeDTO> getAllEmployees() {

        List<Employee> employees = employeeMapper.findAll();
        return employees.stream().map(
                employee -> EmployeeDTO.builder()
                        .id(employee.getId())
                        .firstName(employee.getFirstName())
                        .lastName(employee.getLastName())
                        .email(employee.getEmail())
                        .hireDate(employee.getHireDate())
                        .build())
                .collect(Collectors.toList());
    }

    public EmployeeDTO getEmployeeById(Long id) {
        Employee employee = employeeMapper.findById(id);

        return EmployeeDTO.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .hireDate(employee.getHireDate())
                .build();
    }

    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee = Employee.builder()
                .firstName(employeeDTO.getFirstName())
                .lastName(employeeDTO.getLastName())
                .email(employeeDTO.getEmail())
                .build();

        employeeMapper.insertEmployee(employee);
        employeeDTO.setId(employee.getId());
        return employeeDTO;
    }

    public int deleteEmployee(Long id) {
        return employeeMapper.deleteEmployeeById(id);
    }

    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee employee = Employee.builder()
                .id(id)
                .firstName(employeeDTO.getFirstName())
                .lastName(employeeDTO.getLastName())
                .email(employeeDTO.getEmail())
                .hireDate(LocalDate.now())
                .build();

        employeeMapper.update(employee);
        employeeDTO.setId(employee.getId());
        return employeeDTO;
    }
}
