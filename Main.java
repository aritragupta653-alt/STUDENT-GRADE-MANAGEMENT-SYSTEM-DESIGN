import java.util.*;

public class main {
    public static void main(String args[]){
        //INITIAL CONFIGURATION;
        Subject maths = new Subject(1,"maths",0,"nil","AB");
        Subject english = new Subject(2,"english",0,"nil","AB");
        Subject physics = new Subject(3,"physics",0,"nil","AB");
        Subject chemistry = new Subject(4,"chemistry",0,"nil","AB");
         List<Subject> l = new ArrayList<>();
          l.add(maths);
        l.add(english);

        List<Student> students = new ArrayList<>();
         Student s1 = new Student(1,"ari","cse",l);
          Student s2 = new Student(2,"sai","cse",l);
           Student s3 = new Student(3,"bala","cse",l);
            Student s4 = new Student(4,"arit","cse",l);

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);



       
       
        Scanner s = new Scanner(System.in);
        Teacher T1 = new Teacher(1,"lata","cse");


        int id;
        String subject;
        Student cur = new Student(4,"arit","cse",l);;
        int marks;
        System.out.println("ENTER STUDENT ID TO ENTER MARKS");
        id=s.nextInt();
        s.nextLine();
        for(Student x: students){
            if(x.StudentID==id){
                cur = x;
                break;
            }
        }
       
        System.out.println("ENTER THE SUBEJCT TO ENTER MARKS");
        subject = s.nextLine();
        
        
        System.out.println("ENTER  MARKS");
        marks = s.nextInt();

        for(Subject x:l){
            if(x.SubjectName.equals(subject)){
                T1.assignMarks(cur,x,marks);
            }
        

}
    


        
        


       
    }
    public class admin{
        int adminId;
        String adminName;


       
    }

    //STUDENT CLASS
    public static class Student{
        public int StudentID;
        public String studentName;
        private Map<Subject,Boolean> enrolledSubjects;
        public String department;
       
        public Student(int id,String name , String department, List<Subject> sub){
            enrolledSubjects = new HashMap<>();

            this.StudentID = id;
            this.studentName = name;
            this.department = department;
            for(Subject s:sub){
                enrolledSubjects.put(s,true);
               
            }

        }
       
        public int getMarks(String sub){
            for(Subject s:enrolledSubjects.keySet()){
                if(s.SubjectName==sub){
                    return s.marks;
                }
            }
            return 0;
        }
        

       



    }
    public static class Teacher {
        int TeacherID;
        String TeacherName;
        //List<Subject> HandledSubjects;
        public String department;

        public Teacher(int id,String name, String department){
            //HandledSubjects = new ArrayList<>();
            this.TeacherID = id;
            this.TeacherName = name;
         }




         // assign marks based on student ID;
        public void assignMarks(Student stu,Subject sub,int marks){
            if(marks>=0 && marks<=100){
                {
                    sub.marks=marks;
                    if(marks>=90 && marks<=100){
                        sub.grade="O";
                    }
                    else if(marks>=80 && marks<90){
                        sub.grade="A+";
                    }
                    if(marks>=70 && marks<80){
                        sub.grade="A";
                    }
                    if(marks>=90 && marks<=100){
                        sub.grade="O";
                    }
                    if(marks>=90 && marks<=100){
                        sub.grade="O";
                    }
                    System.out.println("MARKS ADDED SUCCESSFULLY!");


                }
               
            }
            else{
                System.out.println("invalid marks value");
            }


        }

        



    }

    public static class Subject{
        public int SubjectCode;
        public String SubjectName;
        public int marks;
        public String grade;
        public String attendance;

        public Subject(int id,String name,int marks,String grade,String at){
            this.SubjectCode = id;
            this.SubjectName = name;
            this.marks = marks;
            this.grade = grade;
            this.attendance = at;
        }


    }
    
    
    
}