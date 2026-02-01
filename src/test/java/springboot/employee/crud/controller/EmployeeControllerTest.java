package springboot.employee.crud.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import springboot.employee.crud.dto.EmployeeDTO;
import springboot.employee.crud.service.EmployeeService;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockitoBean
        private EmployeeService employeeService;

        @Autowired
        private ObjectMapper objectMapper;

        @Test
        void shouldReturnAllEmployees() throws Exception {
                EmployeeDTO emp1 = EmployeeDTO.builder()
                                .id(1L)
                                .firstName("John")
                                .lastName("Doe")
                                .email("john@example.com")
                                .hireDate(LocalDate.now())
                                .build();

                EmployeeDTO emp2 = EmployeeDTO.builder()
                                .id(2L)
                                .firstName("Jane")
                                .lastName("Doe")
                                .email("jane@example.com")
                                .build();

                List<EmployeeDTO> employees = Arrays.asList(emp1, emp2);

                given(employeeService.getAllEmployees()).willReturn(employees);

                mockMvc.perform(get("/api/employees/findAllEmployees"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.size()").value(employees.size()))
                                .andExpect(jsonPath("$[0].firstName").value("John"));
        }

        @Test
        void shouldReturnEmployeeById() throws Exception {
                EmployeeDTO emp = EmployeeDTO.builder()
                                .id(1L)
                                .firstName("John")
                                .lastName("Doe")
                                .email("john@example.com")
                                .build();

                given(employeeService.getEmployeeById(1L)).willReturn(emp);

                mockMvc.perform(get("/api/employees/findEmployeeById/{id}", 1L))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.firstName").value("John"))
                                .andExpect(jsonPath("$.email").value("john@example.com"));
        }

        @Test
        void shouldCreateEmployee() throws Exception {
                EmployeeDTO inputEmp = EmployeeDTO.builder()
                                .firstName("New")
                                .lastName("Employee")
                                .email("new@example.com")
                                .build();

                EmployeeDTO savedEmp = EmployeeDTO.builder()
                                .id(1L)
                                .firstName("New")
                                .lastName("Employee")
                                .email("new@example.com")
                                .build();

                given(employeeService.createEmployee(any(EmployeeDTO.class))).willReturn(savedEmp);

                mockMvc.perform(post("/api/employees/createEmployee")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(inputEmp)))
                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.id").value(1L))
                                .andExpect(jsonPath("$.firstName").value("New"));
        }

        @Test
        void shouldUpdateEmployee() throws Exception {
                EmployeeDTO updateEmp = EmployeeDTO.builder()
                                .firstName("Update")
                                .lastName("Name")
                                .email("update@example.com")
                                .build();

                EmployeeDTO updatedEmp = EmployeeDTO.builder()
                                .id(1L)
                                .firstName("Updated")
                                .lastName("Name")
                                .email("update@example.com")
                                .build();

                given(employeeService.updateEmployee(anyLong(), any(EmployeeDTO.class))).willReturn(updatedEmp);

                mockMvc.perform(put("/api/employees/updateEmployeeById/{id}", 1L)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(updateEmp)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.firstName").value("Updated"));
        }

        @Test
        void shouldDeleteEmployeeSuccess() throws Exception {
                given(employeeService.deleteEmployee(1L)).willReturn(1);

                mockMvc.perform(delete("/api/employees/deleteEmployeeById/{id}", 1L))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.message").value("刪除成功"))
                                .andExpect(jsonPath("$.deletedCount").value(1));
        }

        @Test
        void shouldDeleteEmployeeNotFound() throws Exception {
                given(employeeService.deleteEmployee(999L)).willReturn(0);

                mockMvc.perform(delete("/api/employees/deleteEmployeeById/{id}", 999L))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.message").value("刪除失敗，找不到該識別碼"));
        }
}
