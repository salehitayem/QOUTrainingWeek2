package repository;

import model.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class StudentRepository {

    private final Map<Integer, Student> students = new HashMap<>();

    public void save(Student student) {
        students.put(student.getId(), student);
    }

    // if the student exist in the map it will return the student else it will return empty optional object
    public Optional<Student> findById(int id) {
        return Optional.ofNullable(students.get(id));
    }

    public boolean existsById(int id) {
        return students.containsKey(id);

    }

    // this method will return all the student in the map
    public Collection<Student> findAll(){
        return students.values();
    }

}
