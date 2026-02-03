package kz.aitu.university_managment.entities.professor;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "professor")
public class professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String fullname;
    private int experience;
    //data pool array



    public professor(int id, String fullname, int experience) {
        this.id = id;
        this.fullname = fullname;
        this.experience = experience;
    }

    public professor() {
    }








    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public String teacher() {
        return this.id + " id: " + this.fullname + " " + this.experience + " years" ;
    }

    @Override
    public String toString() {
        return id + "id: " + fullname + " " + experience + " years";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof professor)) return false;
        professor p = (professor) o;
        return experience == p.experience && Objects.equals(fullname, p.fullname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id,fullname, experience);
    }

}
