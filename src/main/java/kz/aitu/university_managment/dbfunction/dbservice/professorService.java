package kz.aitu.university_managment.dbfunction.dbservice;

import kz.aitu.university_managment.dbfunction.professorJpa;
import kz.aitu.university_managment.entities.professor.professor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class professorService {
   // @Autowired
    @Autowired
    private  professorJpa pJpa;



    public List<professor> getAll(){
       return  pJpa.findAll();
    }

    public Optional<professor> findProfessorById(Long id){
        return pJpa.findById(id);

    }

    public professor saveNewProfessor(professor prof){

        return pJpa.save(prof);
    }

    public professor updateProfessor(Long id){
       Optional<professor> prof=pJpa.findById(id);
        return pJpa.save(prof.get());
    }
    public void deleteProfessor(Long id) {
        if (!pJpa.existsById(id)) {
            throw new RuntimeException("Professor not found with id: " + id);
        }
        pJpa.deleteById(id);
    }


}
