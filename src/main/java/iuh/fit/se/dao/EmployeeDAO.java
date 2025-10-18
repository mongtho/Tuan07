package iuh.fit.se.dao;


import iuh.fit.se.entities.Employee;
import java.util.List;

public interface EmployeeDAO {
    void save(Employee e);
    List<Employee> getAll();
    Employee getById(int id);
    Employee getByIdDirectMapper(int id);
}
