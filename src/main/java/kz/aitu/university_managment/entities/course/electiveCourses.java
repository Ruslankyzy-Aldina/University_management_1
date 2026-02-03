package kz.aitu.university_managment.entities.course;

public class electiveCourses extends courses{
    public electiveCourses() {
        super();
    }

    public  electiveCourses(String subject, Long Id, int credits, int time) {
        super( subject, Id, credits,time);
    }


    @Override
    public String getCourseType() {
        return "Elective";
    }
}
