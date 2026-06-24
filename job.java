import java.util.*;
public class job{
    private int id;
    private String role;
    private int salary;
    private String skill;
    private String company;
    private int year;
    public void addJob(int id, String role,int salary,String skill, String company,int year){
        this.id=id;
        this.role=role;
        this.salary=salary;
        this.skill=skill;
        this.company=company;
        this.year=year;
    }
    public void viewJob(){
        System.out.println(this.id);
        System.out.println(this.role);
        System.out.println(this.salary);
        System.out.println(this.skill);
        System.out.println(this.company);
        System.out.println(this.year);
    }
    public int getyear() {
        return year;
    }

    }

