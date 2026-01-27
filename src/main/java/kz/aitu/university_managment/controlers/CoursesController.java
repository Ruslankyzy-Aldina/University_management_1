package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.entities.course.electiveCourses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@RestController
public class CoursesController {
    @Autowired
    ObjectMapper oMapper;
    @GetMapping("/course")
    public String getElectiveCourse(){
        String jsonMes=null;
        electiveCourses eC=new electiveCourses("web design", 5, 30);

        try{
            jsonMes=oMapper.writeValueAsString(eC);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
    


}
