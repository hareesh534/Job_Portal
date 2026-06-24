public class Job {
    private int id ;
    private String role;
    private int salary;
    private String skill;
    private String Company;
    private int Year;
    public void addJob(int id,String role,int salary,String skill,String Company,int Year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skill=skill;
        this.Company=Company;
        this.Year =Year;
    }
    public void viewJob(){
        System.out.println("job id is"+this.id);
        System.out.println("job role is"+this.role);
        System.out.println("job salary(LPA) is"+this.salary);
        System.out.println("skill requiredis"+this.skill);
        System.out.println("company name is"+this.Company);
         System.out.println("Year  is"+this.Year);

    }
    
}
