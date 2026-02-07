package kz.aitu.university_managment.controlers;

import kz.aitu.university_managment.dbfunction.dbservice.professorService;
import kz.aitu.university_managment.dto.ProfessorCreateDto;
import kz.aitu.university_managment.entities.course.courses;
import kz.aitu.university_managment.entities.professor.professor;
import org.postgresql.util.PSQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class ProfessorController {
    @Autowired
    ObjectMapper oMapper;
    @Autowired
    professorService profSer;


    @GetMapping("/newprofessor")
    public String addProfessor(@RequestBody professor pr){
        String jsonMes=null;
       // professor p=pr//new professor(1,"Zhanar Zhumagilova", 10);
        profSer.saveNewProfessor(pr);
        try{

            jsonMes=oMapper.writeValueAsString(pr);
        }catch (JsonParseException e){
            e.getMessage();
        }


        return jsonMes;
    }
    @PostMapping("/professor")
        public String getProfessors(@RequestBody ProfessorCreateDto prof){
            String jsonMes=null;

            try{
               // profSer.saveNewProfessor();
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
    @GetMapping("/find_professor_by_id/{id}")
    public String findById(@PathVariable Long id){
        String jsonMes=null;

        Optional<professor> prfs=profSer.findProfessorById(id);
        try{
            jsonMes=oMapper.writeValueAsString(prfs.get());
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/update_professor/{id}")
    public String updateProfessor(@PathVariable long id, @RequestParam String fullname){
        String jsonMes=null;
        Optional<professor> profs=  profSer.findProfessorById(id);
        profs.get().setFullname(fullname);
        profSer.saveNewProfessor(profs.get());
        try {
            jsonMes = oMapper.writeValueAsString(profs.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }
    @PostMapping("/delete_professor/{id}")
    public String deleteProfessor(@PathVariable Long id) {
        String jsonMes = null;

        Optional<professor> profrs = profSer.findProfessorById(id);

        profSer.deleteProfessor(id);
        try {
            jsonMes = oMapper.writeValueAsString(profrs.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }




}
