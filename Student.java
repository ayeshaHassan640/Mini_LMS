public class Student {
    private static int nextNumber = 100;
    private String name;
    private String  seatNumber;

    public Student(String name){
        this.name = name;
        this.seatNumber = "B24110006" +String.format("%03d" , nextNumber);
        //seatNumber = "B24110006" + "001";  // Result: B24110006001
        nextNumber++;
    }

    public String getName() {
        return name;
    }

    public String getSeatNumber() {
        return seatNumber;
    }
    public String toString(){
        return name + " - " +seatNumber;
    }
}