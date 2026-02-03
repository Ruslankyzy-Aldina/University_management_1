package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.dbfunction.coursesJpa;
import kz.aitu.university_managment.dto.CourseCreateDto;
import kz.aitu.university_managment.entities.course.courses;
import kz.aitu.university_managment.entities.course.electiveCourses;
import kz.aitu.university_managment.entities.course.mandatoryCourses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import kz.aitu.university_managment.dbfunction.dbservice.coursesService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class CoursesController {
    @Autowired
    ObjectMapper oMapper;
    @Autowired
    coursesJpa cJpa;
    @GetMapping("/course")
    public String getElectiveCourse(){
        String jsonMes=null;
        electiveCourses eC =new electiveCourses("web design", 1L, 5, 30);

        try{
            jsonMes=oMapper.writeValueAsString(eC);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/course")
    public String getMandatoryCourse(@RequestBody CourseCreateDto course){
        String jsonMes=null;

        try{
            jsonMes=oMapper.writeValueAsString(course);
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    
// get_all, find, save, update, delete

    @GetMapping("/get_all_cources")
    public String getAllCourses(){
        String jsonMes=null;
        List<courses> crss=new ArrayList<courses>();
        crss=  cJpa.findAll();
        try{
            jsonMes=oMapper.writeValueAsString(crss);
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes +"/n ALL ";
    }
    @GetMapping("/find_courses_by_id/{id}")
    public String findById(@PathVariable Long id){
        String jsonMes=null;

        Optional<courses> crs=  cJpa.findById(id);
        try{
            jsonMes=oMapper.writeValueAsString(crs.get());
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }

}
