import java.util.*;
public class applicant{
     private long phonenum;
    private String name;
    private String email;
    private int passedout;
    private double cgpa;
    private int jobid;
    public void addJob(long phonenum, String name, String email, int passedout, double cgpa, int jobid){
        this.phonenum=phonenum;
        this.name=name;
        this.email=email;
        this.passedout=passedout;
        this.cgpa=cgpa;
        this.jobid=jobid;
    }
    public void viewJob(){
        System.out.println(this.phonenum);
        System.out.println(this.name);
        System.out.println(this.email);
        System.out.println(this.passedout);
        System.out.println(this.cgpa);
        System.out.println(this.jobid);

    }
}