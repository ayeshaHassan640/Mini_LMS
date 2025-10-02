import java.util.Comparator;

//by using dynamic Array
class Student_List {
    Student[] students;
    int capacity;
    int size;

    //Constructor
    Student_List(int capacity) {
        this.size = 0;
        this.capacity = capacity;
        this.students = new Student[capacity];
    }

    //Copy Cons
    Student_List(Student_List other) {
        this.students = other.students;
        this.size = other.size;
        this.capacity = other.capacity;
    }

    //Adding Student
    public boolean add(Student s) {
        for (int i = 0; i < size; i++) {
            if (students[i].getSeatNumber().equals(s.getSeatNumber())) {
                System.out.println("Student having this seatNumber already exist");
                return false;
            }
        }
        //Check capacity if full or not
        if (size == capacity) {
            int newCapacity = capacity * 2;
            Student[] newArray = new Student[newCapacity];
            for (int i = 0; i < size; i++) {
                newArray[i] = students[i];
            }
            students = newArray;
            capacity = newCapacity;
        }
        //Adding stds
        students[size] = s;
        size++;
        return true;
    }

    //Remove Function
    public boolean del(int index) {
        if (index < 0 || index > size) {
            System.out.println("Error: Index out of Bound Exception.");
            return false;
        }
        //Shift Elemets Left
        for (int i = 0; i < size; i++) {
            students[i] = students[i + 1];
        }
        students[size - 1] = null;
        size--;
        return true;
    }

    //Insert new std at specific index
    public boolean insertAtIndex(int index, Student s) {
        if (index < 0 || index > size) {
            System.out.println("Error: out of Bound Exception");
            return false;
        }
            //check size
            if (size == capacity) {
                int newCapacity = capacity * 2;
                Student[] newArray = new Student[newCapacity];
                for (int i = 0; i < size; i++) {
                    newArray[i] = students[i];
                }
                students = newArray;
                capacity = newCapacity;
            }
            //Shifting Right
            for (int i = size; i > index; i--) {
                students[i] = students[i - 1];
            }
            students[index] = s;
            size++;
            return true;
        }
        //Searching By Name
        public void searchByName (String name){
            for (int i = 0; i < size-1; i++) {
                if (students[i].getName().equals(name)) {
                    System.out.println("Found at index:" + i);
                }
            }
            System.out.println("Name not found");
        }
    //Sorting by seatNumber
    public void sortBySeatNumber() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size - 1; j++) {
                if (students[j] != null && students[j + 1] != null && students[j].getSeatNumber().compareTo(students[j + 1].getSeatNumber()) > 0) {
                    //Swap
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }
    public void displayList(){
        for(int i=0;i<size;i++){
            System.out.println(students[i]);
        }
    }
}