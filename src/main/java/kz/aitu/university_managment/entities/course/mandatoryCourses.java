package kz.aitu.university_managment.entities.course;

public class mandatoryCourses extends courses {
    public mandatoryCourses() {
        super();
    }

    public mandatoryCourses(String subject,Long Id,  int credits, int time) {
        super(subject,Id, credits, time);
    }

    @Override
    public String getCourseType() {
        return "Mandatory";
    }

}
