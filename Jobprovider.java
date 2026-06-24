import java.util.*;

public class JobProvider {
    public void addJob(ArrayList<Job> jobs, Scanner sc) {
        System.out.println("Enter job id");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter job role");
        String role = sc.nextLine();
        System.out.println("Enter salary in LPA");
        int salary = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter job skill");
        String skill = sc.nextLine();
        System.out.println("Enter Company");
        String company = sc.nextLine();
        System.out.println("Enter year");
        int year = sc.nextInt();
        jobs.add(new Job(id, role, salary, skill, company, year));
        System.out.println("Job added successfully");
        System.out.println("------------------------------");
    }
    public void viewJobs(ArrayList<Job> jobs) {
        if (jobs.isEmpty()) {
            System.out.println("No jobs");
            return;
        }

        for (Job j : jobs) {
            j.viewJob();
        }
    }
}