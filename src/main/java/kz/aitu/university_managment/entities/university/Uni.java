package kz.aitu.university_managment.entities.university;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "University")
public class Uni {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Id;
    private String name;
    private int years;
    private String city;

    //data pool array
    @ManyToOne
    private Uni[] universities = new Uni[10];
    private int count = 0;

    public Uni(long Id, String name,String city, int years){
        this.Id=Id;
        this.name=name;
        this.years = years;
        this.city = city;

    }

    public Uni() {

    }
    //adding info into array
    public void addUniversity(Uni u){
        if(count < universities.length){
            universities[count] = u;
            count++;
        }
    }
    //filter
    public void filterByCity(String f_city){
        for(int i =0; i< count; i++){
            if(universities[i].getCity().equalsIgnoreCase(f_city)){
                System.out.println(universities[i].print());
            }
        }
    }
    //search
    public void searchByName(String keyword){
        for(int i=0; i<count; i++){
            if(universities[i].getName().toLowerCase().contains(keyword.toLowerCase())){
                System.out.println(universities[i].name);
            }
        }
    }
    //bubble sort
    public void sortByYears() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (universities[j].years > universities[j + 1].years) {
                    Uni temp = universities[j];
                    universities[j] = universities[j + 1];
                    universities[j + 1] = temp;
                }
            }
        }
    }
    public void showAll() {
        for (int i = 0; i < count; i++) {
            System.out.println(universities[i]);
        }
    }
    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYears(){
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }

    public String getCity() {
        return this.city;
    }
    public void setCity(String City){
        this.city = City;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public String print(){
        return this.Id + this.name + " "+ this.years + " years " + this.city ;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Uni)) return false;
        Uni uni = (Uni) o;
        return years == uni.years &&
                Objects.equals(name, uni.name) &&
                Objects.equals(city, uni.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, city, years);
    }

}
