package az.idtech.sixthmonthtask.service;

import az.idtech.sixthmonthtask.model.Students;
import az.idtech.sixthmonthtask.repository.StudentRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public void save(String name, Integer age) {
        Students student = Students.builder().name(name).age(age).build();

        studentRepository.save(student);
    }

    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    public void update(Long id, String name, Integer age) {
        Students student = studentRepository.findById(id).get();
        student.setName(name);
        student.setAge(age);
        studentRepository.save(student);
    }

    public List<Students> getAll() {
       return studentRepository.findAll();
    }

    public void getById(Long id) {
        studentRepository.findById(id);
    }

    public void buyCourse(Long studentId, Long courseId) {
        Students student = studentRepository.findById(studentId).get();
        student.getCourses().add(az.idtech.sixthmonthtask.model.Courses.builder().id(courseId).build());
        studentRepository.save(student);
    }
}
