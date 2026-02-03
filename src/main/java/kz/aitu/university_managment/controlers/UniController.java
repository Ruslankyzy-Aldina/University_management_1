package kz.aitu.university_managment.controlers;


import kz.aitu.university_managment.dbfunction.UniJpa;
import kz.aitu.university_managment.dbfunction.dbservice.UniService;
import kz.aitu.university_managment.dto.UniCreateDto;
import kz.aitu.university_managment.entities.course.courses;
import kz.aitu.university_managment.entities.university.Uni;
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
}
