package az.idtech.sixthmonthtask.controller;

import az.idtech.sixthmonthtask.model.Students;
import az.idtech.sixthmonthtask.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/getAll")
    public List<Students> getAll() {
       return studentService.getAll();
    }

    @GetMapping("/{id}")
    public void getById(@PathVariable Long id) {
        studentService.getById(id);
    }

    @PatchMapping("/buy/{studentId}/{courseId}")
    public void buyCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        studentService.buyCourse(studentId, courseId);
    }

    @PatchMapping("/update/{id}/{name}/{age}")
    public void update(@PathVariable Long id, @PathVariable String name, @PathVariable Integer age) {
        studentService.update(id, name, age);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }

    @PostMapping("/save/{name}/{age}")
    public void save(@PathVariable String name, @PathVariable Integer age) {
        studentService.save(name, age);
    }
}
