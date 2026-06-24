import java.util.ArrayList;
import java.util.Scanner;
public class main{
    public static void main(String[] args){
        ArrayList<Job> jobs=new ArrayList<>();
         ArrayList<ApplicantDetails> applications = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        Jobprovider jp=new Jobprovider();
        ApplicantProvider ap=new ApplicantProvider();
        while(true){
           System.out.println("welcome to job portal");
            System.out.println("Enter your option");
            System.out.println("1==>job provide");
            System.out.println("2==>job seeker");
            System.out.println("3==>exit");
            int choice=sc.nextInt();
             int option;
            switch(choice){
                case 1:
                 do {
                  System.out.println("Enter your option");
                  System.out.println("1==>add job ");
                  System.out.println("2==>view jobs ");
                  System.out.println("3==>applications");
                  System.out.println("4==>back");
                    option=sc.nextInt(); 
                  switch(option){
                    case 1:
                        Jobprovider.addJob(jobs,sc);
                        break;
                    case 2:
                       Jobprovider.viewJobs(job);
                       break;
                    case 3:
                       Jobprovider.ViewApplicants(applications);
                        break;
                    case 4:
                   break;
                    default:
                     System.out.println("enter valid option");  
                     break;        
                  }
                }
                while(option!=4);
                //System.out.println("job provider");
                break;
                case 2:
                  do { 
                  System.out.println("1==>view job ");
                  System.out.println("2==>filter by year ");
                  System.out.println("3==>applly job");
                  System.out.println("4==>back");
                   option=sc.nextInt(); 
                   switch(option){
                    case 1:
                        Jobprovider.viewJobs(jobs);
                        break;
                    case 2:
                       ApplicantProvider.filterbyYear(jobs.sc);
                        break;  
                    case 3:
                       ApplicantProvider.ApplicantDetails(applications);
                        break; 
                   case 4:
                      break;
                        default:
                       System.out.println("enter valid option");
                        break;  
                   }
                  } while (option!=4);
                  //System.out.println("job seeker");
                   break;
                case 3:
                System.out.println("Thank you");
                //break;
                default:
                    System.out.println("enter valid option");
            }
        }
    }   
}