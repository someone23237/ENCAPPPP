import java.util.ArrayList;

class Course{
private String name;
private int credits;
private double grades;

Course(String name, int credits){
    this.name=name;
    this.credits=credits;
}
public void setgrades(double grades){
    this.grades=grades;
}
public double getgrades(){
    return grades;
}
public int credits(){
    return credits;
}
public String name(){
    return name;
}
public String GetLettergrade(){
    if(grades>=4.0) return "A";
    else if (grades >= 3.7) return "A-";
    else if (grades >= 3.4) return "B+";
    else if (grades >= 3.1) return "B";
    else if (grades >= 2.9) return "B-";
    else return "C";
}
}
class Student{
    private String name;
    private int Id;
    private ArrayList<Course> courses;

Student(String name, int Id){
    this.name=name;
    this.Id=Id;
    courses= new ArrayList<>();


}
public void addCourse(Course course){
    courses.add(course);
}

}










public class Encap {
    public static void main(String[] args) {
        
    }
    
}
