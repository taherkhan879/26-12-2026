import java.util.Scanner;
interface Schedulable {
    // HINT: Declare a method to display schedule details
    void showSchedule();
}

interface Trackable {
    // HINT: Declare a method to display total sessions
    void showTotalSessions();
}

class CoachProfile {
    // HINT: Create a variable to store coach name
String coachName;
    // HINT: Create a constructor
    public CoachProfile(String coachName){
        this.coachName=coachName;
    }
}

class CourseRecord extends CoachProfile {
    // HINT: Create variables to store course name and duration in weeks
String courseName;

int duration;
    // HINT: Create constructor with all required inputs
    public CourseRecord(String coachName,String courseName,int duration){
        super(coachName);
        this.courseName=courseName;
        this.duration=duration;
    }
}

class CoachingBatchTracker extends CourseRecord implements Schedulable, Trackable {
String scheduleType;
public CoachingBatchTracker(String coachName,String courseName,int duration,String scheduleType){
    // HINT: Create a variable to store schedule type (Weekend / Weekday)
super(coachName,courseName,duration);
this.scheduleType=scheduleType;
}
    // HINT:
    // 1. Create constructor with all required inputs
    // 2. Call parent constructor using super(...)

    // HINT: Implement showSchedule() method
    public void showSchedule(){
        System.out.println("Coach: "+coachName);
        System.out.println("Course: "+courseName);
            System.out.println("Duration: "+duration+" weeks");
                System.out.println("Schedule: "+scheduleType);
              
                
    }

    // HINT: Implement showTotalSessions() method
public void showTotalSessions(){
      if(scheduleType.equals("Weekend")){
                        System.out.println("Weekend batch: Classes on Saturday and Sunday.");
                         System.out.println("Total sessions: "+duration*2);
                }else{
                     System.out.println("Weekday batch: Classes from Monday to Friday.");
                      System.out.println("Total sessions: "+duration*5);
                }
                 
}


}
class main{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        String coachName=sc.nextLine();String courseName=sc.nextLine();int duration=sc.nextInt(); sc.nextLine();String scheduleType=sc.nextLine();
        CoachingBatchTracker c=new CoachingBatchTracker(coachName,courseName,duration,scheduleType);
        c.showSchedule();
        c.showTotalSessions();
        sc.close();
    }
}
