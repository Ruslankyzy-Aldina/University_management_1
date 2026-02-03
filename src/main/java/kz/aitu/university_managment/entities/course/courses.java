package kz.aitu.university_managment.entities.course;

import jakarta.persistence.*;

import java.util.Arrays;
import java.util.Objects;

@Entity
@Table(name = "courses")
public class courses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String subject;
    private int credits;
    private int time;
    //data pool array

    //constructor
    public courses(String subject, Long Id, int credits, int time ){
        this.subject = subject;
        this.Id = Id;
        this.credits = credits;
        this.time = time;
    }
    public courses(){

    }




    //parameters
    public String getSubject(){
        return subject;
    }
    public void setSubject(String subject){
        this.subject=subject;
    }

    public int getCredits() {
        return credits;
    }
    public void setCredits(int credits){
        this.credits = credits;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    //methods
    public String program(){
        return this.Id + this.subject + " "+ this.credits+ " credits " + this.time +" hours";
    }

    @Override
    public String toString() {
        return "courses{" +
                "subject='" + subject + '\'' +
                ", Id=" + Id +
                ", credits=" + credits +
                ", time=" + time +

                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof courses)) return false;
        courses c = (courses) o;
        return credits == c.credits &&
                time == c.time &&
                Objects.equals(subject, c.subject);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subject, Id, credits, time);
    }

}
