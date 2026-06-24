import java.time.Year;
import java.util.ArrayList;
import java.util.Scanner;

public class JobProvider {
    public void addJob(ArrayList<Job> jobs,Scanner sc){
        System.out.println("enter job id");
        int id=sc.nextInt();
        System.out.println("enter job role");
        String role=sc.nextLine();
        System.out.println("enter salary in LPA");
        int salary=sc.nextInt();
        System.out.println("enter job skill");
        String skill=sc.nextLine();
        System.out.println("enter Company");
        String Company=sc.nextLine();
        System.out.println("enter Year");
        String Year=sc.nextLine()
        jobs.add(new Job(id,  role, salary, skill, Company, Year));
        System.out.println("job added Successfully");

    }
    public void viewJobs(ArrayList<Job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(Job j:jobs){
            System.out.println(j);
        }
    }
   
    }
    
