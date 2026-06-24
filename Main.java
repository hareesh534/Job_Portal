import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static void main(String[] args){
    ArrayList<Job> jobs = new ArrayList<>();
    ArrayList<ApplicantDetails> applications = new ArrayList<>();
    Scanner sc= new Scanner(System.in);
     JobProvider jobProvider = new JobProvider();
    Applicant applicant= new Applicant();
    while(true){
        System.out.println("Welcome to job portal");
        System.out.println("Enter an option");
        System.out.println("1==> Job provider");
        System.out.println("2==> Job seeker");
        System.out.println("3==> Exit");
        int choice=sc.nextInt();
         int option;
        switch (choice) {
            case 1:
                do{
                    System.out.println("Enter an option");
                    System.out.println("1==> Add Job");
                    System.out.println("2==> View Jobs");
                    System.out.println("3==> Applicaton");
                    System.out.println("4==> Back");
                    option=sc.nextInt();
                    switch (option) {
                        case 1:
                           jobProvider.addJob(jobs, sc);
                            break;
                        case 2:
                            jobProvider
                    
                        default:
                            System.out.println("enter valid option");
                            break;
                    }
                }while (option!=4);

                    System.out.println("job provider");
                    break;
            case 2:
                do {
                     System.out.println("1==> View Job");
                    System.out.println("2==> filter by year");
                    System.out.println("3==> Apply job");
                    System.out.println("4==> Back");
                    option=sc.nextInt();
                    switch (option) {
                        case 1:
                            System.out.println("all jobs");
                            break;
                        case 2:
                            System.out.println("filer by year");
                            break;
                        case 3:
                            System.out.println("Apply jobs");
                            break;                   
                        default:
                                System.out.println("enter valid choice");
                            break;
                    }
                }while (option!=4);
            System.out.println("job seeker");
            break;
            case 3:
            System.out.println("Thank you");
            break;
                default:
                    System.out.println("enter valid option");
                break;
        }
    }
}
    
}