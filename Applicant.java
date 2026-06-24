import java.util.ArrayList;
import java.util.Scanner;

public class Applicant {
    public void seekerApplicantions(ArrayList<ApplicantDetails> applications,Scanner sc){
        System.out.println("enter name");
        String name =sc.nextLine();
        System.out.println("enter phno is");
        long phno=sc.nextLong();
        System.out.println("enter email is");
        String email =sc.nextLine();
        System.out.println("enter passout");
        int passdout =sc.nextInt();f
        System.out.println("enter cgpa");
        double cgpa =sc.nextDouble();
        System.out.println("enter jobid");
        int jobid=sc.nextInt();
        applications.add(new ApplicantDetails(name,phno,email,passdout,cgpa,jobid));
        System.out.println("job applied successfully");
    }
    public void filterByYear(ArrayList<Job>Jobs,Scanner sc){
        System.out.println("enter year to filter");
   int Year=sc.nextInt();
    boolean found = false;
    for(Job j: Jobs){
        if(Year==j.getYear()){
            j.viewJob();
            found=true;
        }
    }
     if(found=false){
        System.out.println("no jobs found");
     }
    }
}
