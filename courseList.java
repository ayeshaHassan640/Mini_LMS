import java.util.ArrayList;

//by using Static Array
public class courseList {
    int size;
    int capacity;
    String[] courseName;
    int[] courseCode;
    courseList(int capacity){
    this.capacity=capacity;
    this.size=0;
    this.courseName=new String[capacity];
    this.courseCode=new int[capacity];
    }
    courseList(courseList other){
        this.capacity=other.capacity;
        this.size=other.size;
        this.courseName=other.courseName;
        this.courseCode=other.courseCode;
    }
    // Add method
    public void addCourse(String name, int code){
        if(size < capacity){
            courseName[size] =name;
            courseCode[size] = code;
            size++;
        } else {
            System.out.println("Course list is full!");
        }
    }
    public String toString(){
        return "Name:"+courseName +",CourseCode"+courseCode;
    }
}
