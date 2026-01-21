package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.entities.course.electiveCourses;
import kz.aitu.university_managment.entities.professor.professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
@RestController
public class ProfessorController {
    @Autowired
    ObjectMapper oMapper;
    @GetMapping("/professor")
    public String getElectiveCourse(){
        String jsonMes=null;
        professor p=new professor("Zhanar Zhumagilova", 10);

        try{
            jsonMes=oMapper.writeValueAsString(p);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
}
