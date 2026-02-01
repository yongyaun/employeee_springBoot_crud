package springboot.employee.crud.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import springboot.employee.crud.entity.Employee;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    @Select("SELECT * FROM EMPLOYEE")
    List<Employee> findAll();

    @Select("SELECT * FROM EMPLOYEE WHERE id = #{id}")
    Employee findById(Long id);

    @Insert("INSERT INTO EMPLOYEE (FIRST_NAME, LAST_NAME, EMAIL) VALUES (#{firstName}, #{lastName}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertEmployee(Employee employee);

    @Delete("DELETE FROM EMPLOYEE WHERE ID = #{id}")
    int deleteEmployeeById(Long id);

    @Update("UPDATE EMPLOYEE SET first_name=#{firstName}, last_name=#{lastName}, " +
            "email=#{email}, hire_date=#{hireDate} WHERE id=#{id}")
    int update(Employee employee);
}
