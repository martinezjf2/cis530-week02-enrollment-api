package edu.bellevue.cis530.week02.repository;

import edu.bellevue.cis530.week02.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final Map<Long, Student> students = new LinkedHashMap<>();
    private Long nextId = 1L;

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }

    public Student save(Student student) {
        student.setId(nextId++);
        students.put(student.getId(), student);
        return student;
    }

    public Student update(Long id, Student student) {
        student.setId(id);
        students.put(id, student);
        return student;
    }

    public void delete(Long id) {
        students.remove(id);
    }
}