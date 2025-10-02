import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student_List list = new Student_List(2);
        System.out.println("Do you want to add students in list?");
        System.out.println("1-Yes" + "\n2-NO");
        int answer1 = sc.nextInt();
        sc.nextLine();
        if (answer1 == 1) {
            System.out.println("How many students do you want to add?");
            int numOfStd = sc.nextInt();
            sc.nextLine(); // buffer clear karo
            for (int i = 0; i < numOfStd; i++) {
                System.out.println("Enter name of student" + (i + 1));
                String name = sc.nextLine();
                list.add(new Student(name));
                list.displayList();
            }
        }
                //using delete function
                System.out.println("Do you want to remove any student from list?");
                System.out.println("1-Yes"+"\n2-No");
                int answer2=sc.nextInt();
                sc.nextLine();
                if(answer2==1){
                    System.out.println("Enter index to remove student:");
                    int index= sc.nextInt();
                    list.del(index);
                }

        //using insert function
        System.out.println("do you want to insert student at specific student?");
        System.out.println("1-Yes"+"\n2-No");
            int answer3=sc.nextInt();
            sc.nextLine();
            if(answer3==1){
                System.out.println("Enter index where you want to add student:");
                int index= sc.nextInt();
                sc.nextLine();
                System.out.println("Enter name:");
                String name= sc.nextLine();
                list.insertAtIndex(index,new Student(name));
                list.displayList();
            }

        //using search function
        System.out.println("Do you want to search student by name");
        System.out.println("1-Yes"+"\n2-No");
        int answer4= sc.nextInt();
        sc.nextLine();
        if(answer4==1){
            System.out.println("Enter name which you want to search");
            String name= sc.nextLine();
            list.searchByName(name);
        }
        //using sort Function
        System.out.println("Do you want to sort the list?");
        System.out.println("1-Yes"+"\n2-No");
        int answer5=sc.nextInt();
        if(answer5==1){
            list.sortBySeatNumber();
        }
        list.displayList();
    }
}