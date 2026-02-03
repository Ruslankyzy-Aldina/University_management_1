package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.dbfunction.dbservice.professorService;
import kz.aitu.university_managment.dto.ProfessorCreateDto;
import kz.aitu.university_managment.entities.professor.professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProfessorController {
    @Autowired
    ObjectMapper oMapper;
    @Autowired
    professorService profSer;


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
    @PostMapping("/professor")
        public String getProfessors(@RequestBody ProfessorCreateDto prof){
            String jsonMes=null;

            try{
                jsonMes=oMapper.writeValueAsString(prof);
            }catch (JsonParseException m){
                m.getMessage();
            }
            return jsonMes;
        }


        @GetMapping("/get_all_professors")
        public String getAll(){
            String jsonMes=null;

            try{
                List<professor> prfs=new ArrayList<professor>();
                prfs=profSer.getAll();
                jsonMes=oMapper.writeValueAsString(prfs);
            }catch (JsonParseException m){
                m.getMessage();
            }
            return jsonMes;
            }



}
