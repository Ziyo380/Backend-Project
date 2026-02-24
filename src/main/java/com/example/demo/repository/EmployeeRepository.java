package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

import static javax.swing.text.html.HTML.Tag.SELECT;
import static org.hibernate.grammars.hql.HqlParser.FROM;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // базовые CRUD операции уже встроены
    @Query("select e from Employee e where e.name =:name and e.lastname=:lastname")
    List<Employee> findAll(@Param("name") String name,
                           @Param("lastname") String lastname);

    List<Employee> findAllByNameAndLastname(String name, String lastname);

    @Query(value = "SELECT * FROM employee e where e.last  name=:name", nativeQuery = true)
    List<Employee> findAll(@Param("name") String name);

    List<Employee> findAllByNameLike(String name);
}
