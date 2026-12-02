package org.example;


public class Student {
    //=== Attributes  ===
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;



    //=== Constructors  ===
    public Student(int id, String name) {
        this(id, name, 0, 0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;

    }

    //=== Getters  ===
    public String getName() {

        return name;
    }

    public int getId() {

        return id;
    }

    //=== Student Count ===
    public static int getStudentCount() {
        return studentCount;
    }


    //=== Grade Setters,  Getters  and Validation ===
    public void setMathGrade(double mathGrade) {
        if (0 > mathGrade || mathGrade > 100) {
            System.out.println("invalid grade");
        } else {
            this.mathGrade = mathGrade;
        }

    }
    public double getMathGrade() {
        return mathGrade;
    }




    public void setScienceGrade(double scienceGrade) {
        if (0 > scienceGrade || scienceGrade > 100) {
            System.out.println("invalid grade");
        } else {
            this.scienceGrade = scienceGrade;
        }

    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    //=== Calculate Average ===
    public double getAverage() {
        return (scienceGrade + mathGrade) / 2;


    }
    //=== Student Status ===
    public String getStatus(){
        if(getAverage()>= 60){
            return "pass";
        }
        return "fail";
    }
    //=== Students Information ===
    public void displayInfo(){
        System.out.println("ID: " +id);
        System.out.println("Name: "+ name);
        System.out.println("Math Grade: "+ mathGrade);
        System.out.println("Science Grade: "+ scienceGrade);
        System.out.println("Average: "+ getAverage());
        System.out.println("Status: "+ getStatus());



    }
}
