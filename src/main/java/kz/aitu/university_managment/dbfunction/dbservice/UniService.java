package kz.aitu.university_managment.dbfunction.dbservice;

import kz.aitu.university_managment.dbfunction.UniJpa;

import kz.aitu.university_managment.entities.university.Uni;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UniService {
    @Autowired
    private UniJpa UJpa;


    public List<Uni> getAll(){
        return  UJpa.findAll();
    }

    public Optional<Uni> findUniById(Long id){
        return UJpa.findById(id);

    }

    public Uni saveNewUni(Uni university){

        return UJpa.save(university);
    }

    public Uni updateUni(Long id){
        Optional<Uni> University= UJpa.findById(id);
        return UJpa.save(University.get());
    }
    public void deleteUniversity(Long id) {
        if (!UJpa.existsById(id)) {
            throw new RuntimeException("University not found with id: " + id);
        }
        UJpa.deleteById(id);
    }
    //delete
}
