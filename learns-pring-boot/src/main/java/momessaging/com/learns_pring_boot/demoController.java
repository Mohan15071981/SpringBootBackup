package momessaging.com.learns_pring_boot;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class demoController {
    @RequestMapping("/courses")
    List<Course> RetrieveAllCourses(){
    return Arrays.asList(
      new Course("1", "SpringBoot1", "Ranga"),
      new Course("2", "SpringBoot2", "Ranga"),
      new Course("3", "SpringBoot3", "Ranga"),
      new Course("4", "SpringBoot4", "Ranga")
    );
}


}
