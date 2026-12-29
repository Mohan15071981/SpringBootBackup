package momessaging.com.learns_pring_boot;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseController {
    @RequestMapping("/courses1")
    public List<Course> getAllCourses(){
        return List.of(new Course("1", "book1", "Auther1"),
                new Course("2", "book2", "Auther2"),
                new Course("3", "book3", "Auther3"));
        }
    }


