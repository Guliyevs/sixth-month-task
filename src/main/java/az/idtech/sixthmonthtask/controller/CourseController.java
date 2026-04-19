package az.idtech.sixthmonthtask.controller;

import az.idtech.sixthmonthtask.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping()
    public void save(String title) {
        courseService.save(title);
    }

    @GetMapping("/getAll1")
    public void getAll() {
        courseService.getAll();
    }

    @GetMapping("/{id}")
    public void getById(@PathVariable Long id) {
        courseService.getById(id);
    }

    @DeleteMapping
    public void delete(@RequestParam Long id) {
        courseService.delete(id);
    }
    @PutMapping
    public void update(@RequestParam Long id, @RequestParam String title) {
        courseService.update(id, title);
    }


}
