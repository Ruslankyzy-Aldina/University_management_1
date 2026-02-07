package kz.aitu.university_managment.controlers;


import kz.aitu.university_managment.dbfunction.UniJpa;
import kz.aitu.university_managment.dbfunction.dbservice.UniService;
import kz.aitu.university_managment.dto.UniCreateDto;
import kz.aitu.university_managment.entities.course.courses;
import kz.aitu.university_managment.entities.professor.professor;
import kz.aitu.university_managment.entities.university.Uni;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class UniController {
    @Autowired
    ObjectMapper oMapper;
    @Autowired
    UniService uniSer;
    @GetMapping("/university")
    public String getUni(){
        String jsonMes=null;
        Uni u=new Uni(1, "AITU", "Astana", 7);

        try{
            jsonMes=oMapper.writeValueAsString(u);
        }catch (JsonParseException e){
            e.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/new-university")
    public String getUniversity(@RequestBody UniCreateDto uni){
        String jsonMes=null;

        try{
            jsonMes=oMapper.writeValueAsString(uni);
        }catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    @GetMapping("/get_all_universities")
    public String getAllUniversities(){
        String jsonMes=null;

        try{
            List<Uni> unis =new ArrayList<Uni>();
            unis=  uniSer.getAll();
            jsonMes=oMapper.writeValueAsString(unis);
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    @GetMapping("/find_university_by_id/{id}")
    public String findById(@PathVariable Long id){
        String jsonMes=null;

        Optional<Uni> unis=uniSer.findUniById(id);
        try{
            jsonMes=oMapper.writeValueAsString(unis.get());
        } catch (JsonParseException m){
            m.getMessage();
        }
        return jsonMes;
    }
    @PostMapping("/update_university/{id}")
    public String updateUnk(@PathVariable long id, @RequestParam String name){
        String jsonMes=null;
        Optional<Uni> unis =  uniSer.findUniById(id);
        unis.get().setName(name);
        uniSer.saveNewUni(unis.get());
        try {
            jsonMes = oMapper.writeValueAsString(unis.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }
    @PostMapping("/delete_university/{id}")
    public String deleteUniversity(@PathVariable Long id) {
        String jsonMes = null;

        Optional<Uni> unis = uniSer.findUniById(id);

        uniSer.deleteUniversity(id);
        try {
            jsonMes = oMapper.writeValueAsString(unis.get());
        }catch(JsonParseException e){
            System.out.println("Something goes wrong"+ e);
        }
        return jsonMes;
    }

}
