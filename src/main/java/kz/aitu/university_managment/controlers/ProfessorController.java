package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.entities.professor.professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
@RestController
public class ProfessorController {
    @Autowired
    ObjectMapper oMapper;
    @GetMapping("/professor")
    public String getProfessor(){
        String jsonMes=null;
        professor p=new professor(1,"Zhanar Zhumagilova", 10);

        try{
            jsonMes=oMapper.writeValueAsString(p);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/professors")
        public String getProfessors(@RequestBody professor p){
            String jsonMes=null;

            try{
                jsonMes=oMapper.writeValueAsString(p);
            }catch (JsonParseException m){
                m.getMessage();
            }
            return jsonMes;
        }

}
