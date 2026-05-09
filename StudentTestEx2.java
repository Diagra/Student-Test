
import java.util.*;

//To capture the student Marks
class Marks{
int cat1,cat2;
int exam;
Marks(){
    cat1=(int)Math.ceil(Math.random()*20);
    cat2=(int)Math.ceil(Math.random()*10);
    exam=(int)Math.ceil(Math.random()*70);
}//End of constructor
public int getCat1(){
    return cat1;
}//End of getcat1()
public int getCat2(){
    return cat2;
}//End of getcat2
public int getExam(){
    return exam;
}//End of getexam()
}//End of class marks
//The student class. No methods. Equivalent to a struct in c++ class Student extends
class Student extends Marks{
    int stId;
    String fname;
    String mname;
    String lname;
    String dob;
    Marks []mk=new Marks[7];//All the seven subjects.
}
    public class StudentTestEx2{
    static Scanner scan=new Scanner(System.in);
    //Array of subject names.
    static String subjects []={"OOP1","Operating Systems","Networking","OOP2","Internet Technology","Java Servelets","Database Administration"};
    //Array of object types.
    static String codes []={"CMT001","CMT002","CMT003","CMT004","CMT005","CMT006"};
    //Array of students
    static Student []st;
    static int s;
    //The main function.
    public static void main(String [] args){
        System.out.println("Enter the number of students in the class");
        s = scan.nextInt();
        st=createClass(s);
        //Using the menu to give the flexibility of what to do 
        menu();//Calling the recursive menu function
    }//End of main
    //A method that creates a class of students as an array and then return it
    public static Student [] createClass(int x){
        String
        fnames[]={"Jane","John","Maggy","Joyce","Beth","Jude","James","Walter","Joseph","Teddy","Francis","Brian"};
        String
        mnames[]={"Wangui","Mwatha","Wanjiru","Wangui","Maina","Maina","Akolo","Aug","Otieno","THuo","Mwangi","Kamau"};
    String
    lnames[]={"Kamau","Wangu","Thuo","Apr","Kahuho","Kingoo","Kariri","Ochieng","Ouko","Kamau"
    ,"Kariri","Mburu"};
    String
    dobs[]={"11/13/1994","11/10/1984","11/9/1974","11/13/2000","11/13/1989","11/13/1994","10/13/1964","6/6/1994","17/3/1993","11/13/1992","3/6/1990","11/13/1963"};
        Student []s=new Student[x];//A class is an array of student
        for(int i=0; i<s.length;i++){
            s[i]=new Student();
            int stnum = 1010000+(int)(Math.ceil(Math.random()*999));//Generating the number randomly.
        s[i].stId=stnum;
        int rand=(int)Math.ceil(Math.random())*11;
        s[i].fname=fnames[rand];
        s[i].mname=mnames[rand];
         s[i].lname=lnames[rand];
        s[i].dob=dobs[rand];
        for(int j=0; j<s[i].mk.length;j++){
            s[i].mk[j]=new Marks();
        }

        }
        return s; //Returning the array
    }//create class
    //A function that returns and object of type marks
    public static Marks getMark(){
        Marks M = new Marks();
        M.cat1=(int)Math.ceil(Math.random()*20);
          M.cat2=(int)Math.ceil(Math.random()*10);
            M.exam=(int)Math.ceil(Math.random()*70);
            return M;
    }//End of marks
    //A function that process student Marks 
    public static void processMarks(Marks mk){
        int tcats=mk.getCat1()+mk.getCat2();
        int texam=tcats+mk.getExam();
        String gde=grading(texam);
        String out="\t" +mk.getCat1()+"\t"+mk.getCat2()+"\t"+tcats+"\t"+mk.getExam()+"\t"+texam+"\t"+gde;
        System.out.format("%1$10s %n", out);

    } //End of process Marks
    //A function that receives a student object and print the score card
    public static void PrintScoreCard(Student s){
        printHead();
        printStudentDetails(s);
        for(int i=0; i<s.mk.length; i++){
            System.out.println(codes[i]+"\t "+subjects[i]);
            processMarks(s.mk[i]);
        }
    }
    //A function that receives an array of student object and print the class performance list
    public static void printClassPerformance( Student []s){
        printHead2();
        for(int i=0;i<s.length;i++){
            printStudentDetails2(s[i]);
        }

    }
    //A function prints the head section of the performance list
    public static void printHead(){
        System.out.println("\n\n\t\tCatholic University of Eastern Africa\n \t\t\tEnd of Semester Examination Result \n\tFaculty: \tFaculty of Science");
        System.out.println("Department of Computer Science\n");
    }
    // a function that receieves a astudent object and print the details for a scorecard
    public static void printStudentDetails(Student x){
        System.out.println("\t\tNumber: "+"\tStudent Name:"+x.fname+""+x.mname+""+x.lname);
        System.out.println("\nUnit Code\tUnit Name\t\tCAT1\tCAT2\tTOTALCATS\tEXAM\tAGGREGATE\tGRADE:");
        System.out.format("%1$9s %2$9s %3$11s %4$4s %5$4s %6$4s %7$4s %8$4s %n", "Units Code","Unit Name","\tCAT1","CAT2","TOTALCATS","EXAM","AGGREGATE","GRADE");
        
    }
    //This method prints the exam head section of the performance list
    public static void printStudentDetails2(Student x){
        System.out.println(x.stId+ " "+x.fname +" "+x.mname+" "+x.lname +" ");
        for(int j=0;j<x.mk.length;j++){
            processMarks2(x.mk[j]);//Calling processMarks() method.
    }
    System.out.println();
}
//This method prints the exam head section of the performance list
public static void printHead2(){
    System.out.println("\t\tCatholic University of Eastern Africa\n\t\tEnd of Semester Examination Result\n\t\tFaculty: \tFaculty of Science");
    System.out.println("Department: Computer Science \n\n\t\tClass Performance List");
    System.out.println("\t\t\tOOP1\tOperating System\tNetworking\tOOP2\tInternet Techology\tjava Servelets\tDatabase Administration");
    System.out.println("Number\t\tNames\t\tExam Grade\tExam Grade\tExam Grade\tExam Grade\tExam Grade\tExam Grade\tExam Grade");
    System.out.println("\t\t\t..........................................................");
}
//This method is used to process and print the exam and the corresponding grade
public static void processMarks2(Marks mk){
    int tcats = mk.getCat1()+mk.getCat2();
    int texam = tcats+mk.getExam();
    System.out.println("\t" + texam +" "+grading(texam));
}
//A method return the grade of a given marks
public static String grading(double m){
    String gde;
    if(m>70)
        gde="A";
    else 
        if(m>=60)
    gde="B";
    else 
        if (m>=50) 
            gde="C";
        else 
            if(m>=40)
                gde="D";
            else 
                gde=("F");
            return gde;

}
//A method that creates an array of Marks and return them
public static Marks [] getMarks(){
    Marks []x=new Marks[7];
    for(int j=0;j<7;j++){
        x[j]=new Marks();

    }
    return x;
}
//The menu function
public static void menu(){
    int option;
    System.out.println("Enter [1] to Print Student Score Card ");
    System.out.println("Enter [2] to Print Class List ");
    System.out.println("Enter [3] to exit the system ");
    option=scan.nextInt();
    switch (option) {
        case 1:
            for(int i=0;i<s;i++){
                PrintScoreCard(st[i]);
            }
            break;
            case 2:
                printClassPerformance(st);
                break;
                case 3: 
                System.out.println("You chose to exit tyhe system");
                System.exit(0);
                break;
    
        default:
            System.out.println("Invalid option");
            break;
    }
    menu();

}


}
