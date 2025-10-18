package iuh.fit.se.dao.daoImpl;

import iuh.fit.se.dao.EmployeeDAO;
import iuh.fit.se.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void save(Employee e) {
        String sql = "INSERT INTO employee (name, role) VALUES (?, ?)";
        jdbcTemplate.update(sql, e.getName(), e.getRole());
    }

    @Override
    public List<Employee> getAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Employee.class));
    }

    @Override
    public Employee getById(int id) {
        String sql = "SELECT * FROM employee WHERE id=?";
        return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class), id);
    }

    @Override
    public Employee getByIdDirectMapper(int id) {
        String sql = "SELECT id, name, role FROM employee WHERE id=?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("role")), id);
    }
}
