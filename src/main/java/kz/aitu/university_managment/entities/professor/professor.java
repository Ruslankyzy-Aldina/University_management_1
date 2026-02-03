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
    @ManyToOne
    private professor[] professors = new professor[10];
    private int count = 0;


    public professor(int id, String fullname, int experience) {
        this.id = id;
        this.fullname = fullname;
        this.experience = experience;
    }

    public professor() {
    }

    //adding info into array
    public void addProfessor(professor p) {
        if (count < professors.length) {
            professors[count] = p;
            count++;
        }
    }

    //filtering
    public void filterByExperience(int minYears) {
        for (int i = 0; i < count; i++) {
            if (professors[i].getExperience() >= minYears) {
                System.out.println(professors[i].teacher());
            }
        }
    }

    //searching
    public void searchByFullname(String keyword) {
        for (int i = 0; i < count; i++) {
            if (professors[i].getFullname().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(professors[i].fullname);
            }
        }
    }

    //bubble sort
    public void sortByExperience() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - 1; j++) {
                if (professors[i].experience > professors[j + 1].experience) {
                    professor temp = professors[j];
                    professors[j] = professors[j + 1];
                    professors[j + 1] = temp;
                }
            }
        }
    }

    public void showAll() {
        for (int i = 0; i < count; i++) {
            System.out.println(professors[i]);
        }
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
