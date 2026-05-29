package com.logesh.JDBCExample.repo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.logesh.JDBCExample.model.Student;


@Repository
public class StudentRepo {

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student s1) {
        String sql = "INSERT INTO STUDENT (rollNo, name, mark) VALUES (?, ?, ?)";
        int rowsAffected = jdbcTemplate.update(sql, s1.getRollNo(), s1.getName(), s1.getmark());

        System.out.println("Saving student: " + s1.getName() + " | Rows affected: " + rowsAffected + " | SQL: " + sql);
    }

    public List<Student> findAll() {

        String sql = "SELECT * FROM STUDENT";

        /*RowMapper<Student> mapper = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student student = new Student();
                student.setRollNo(rs.getInt("rollNo"));
                student.setName(rs.getString("name"));
                student.setmark(rs.getInt("mark"));
                return student;
            }
        };

        return jdbcTemplate.query(sql,mapper);*/

        return jdbcTemplate.query(sql, (rs,rowNum) -> {
                Student student = new Student();
                student.setRollNo(rs.getInt("rollNo"));
                student.setName(rs.getString("name"));
                student.setmark(rs.getInt("mark"));
                return student;
            });
    }
    
}
