package az.idtech.sixthmonthtask.service;

import az.idtech.sixthmonthtask.repository.CourseRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Data
@RequiredArgsConstructor
@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public void save(String title) {
        courseRepository.save(az.idtech.sixthmonthtask.model.Courses.builder().title(title).build());
    }

    public void getAll() {
        courseRepository.findAll();
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }

    public void update(Long id, String title) {
        az.idtech.sixthmonthtask.model.Courses course = courseRepository.findById(id).get();
        course.setTitle(title);
        courseRepository.save(course);
    }

    public void getById(Long id) {
        courseRepository.findById(id);
    }
}
