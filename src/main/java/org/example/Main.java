package org.example;

import java.util.Objects;
import java.util.Scanner;

    public class Main {
        void main() {
            Scanner scanner =new Scanner(System.in);
            int studentsNum;
         do {
             System.out.println("Enter Students Num(positive number)");
             studentsNum =scanner.nextInt();

         }while (studentsNum <= 0);
            Student[] students =new Student[studentsNum];


            for(int i =0;i<students.length;i++) {
                int  id;
                do {
                    System.out.println("Please Enter Student ID: ");
                    id = scanner.nextInt();
                }while (!isIdUnique(students,id,i));
                System.out.println("Please Enter Student Name: ");
                scanner.nextLine();
                String name = scanner.nextLine();
                double mathGrade= maths(scanner);
                double scienceGrade =science(scanner);
                students[i] = new Student(id,name,mathGrade,scienceGrade);

            }

            //==== Menu ====
            int choice;
            do {
                theMenu();
                 choice=scanner.nextInt();
                switch (choice){
                    case 1:
                        displayAll(students);
                        break;

                    case 2:
                        searchById(students,scanner);
                        break;
                    case 3:
                        updateGrades(students,scanner);
                        break;
                    case 4:
                        highestAverage(students);
                        break;
                    case 5:
                        passedStudents(students);
                        break;
                    case 6:
                        totalPassAndFail(students);
                        break;
                    case 7:
                        sortStudentsByAverage(students);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        break;

                }


            }while (choice!=0);







          }


          //===Student ID Validation===
          public static boolean isIdUnique(Student[]students,int id, int currentIndex){
              for(int i =0;i<currentIndex;i++){
                  if(students[i].getId()==id){
                      return false;
                  }
              }
              return true;
          }

          //===Grade Input & Validation ===
          public static double maths(Scanner scanner){
              double mathGrade;
            do {
                System.out.println("Enter math grade: ");
                 mathGrade = scanner.nextInt();
            }while (0>mathGrade||mathGrade>100);

            return mathGrade;
          }
        public static double science(Scanner scanner) {
            double scienceGrade;
            do {
                System.out.println("Enter science grade: ");
                scienceGrade = scanner.nextInt();
            } while (0 > scienceGrade || scienceGrade > 100);
            return scienceGrade;
        }

        //====Display All Students===
        void displayAll(Student[]students){
            for(int i =0;i<students.length;i++){
                students[i].displayInfo();

            }
        }

        // ====Search Student By ID===
        void searchById(Student[]students,Scanner scanner){
            boolean idFound =false;
            System.out.println("Enter Student Id: ");
            int searchById = scanner.nextInt();
            for(int i =0;i<students.length;i++){
                if(students[i].getId() ==searchById){
                    students[i].displayInfo();
                    idFound = true;
                    break;

                }


            }
            if (!idFound){
                System.out.println("Student Not Found!");
            }

        }

        //===Update grades===
        void updateGrades(Student[]students,Scanner scanner){
            boolean idFound =false;
            System.out.println("Enter Student Id: ");
            int searchById = scanner.nextInt();
            for(int i =0;i<students.length;i++){
                if(students[i].getId() ==searchById){
                    students[i].displayInfo();
                    idFound = true;
                    System.out.println("Update Math Grade");
                    double mathGrade =maths(scanner);
                    students[i].setMathGrade(mathGrade);
                    System.out.println("Update science Grade");
                    double scienceGrade=science(scanner);
                    students[i].setScienceGrade(scienceGrade);

                    break;

                }


            }
            if (!idFound){
                System.out.println("Student Not Found!");
            }


        }


        //===Student With Highest Average===
        void highestAverage(Student[]students){
            Student highestAverage=students[0];
            double theAverage=0;
            for (int i=0; i<students.length;i++){
                if(theAverage < students[i].getAverage()){
                    theAverage =  students[i].getAverage();
                    highestAverage =students[i];
                }


            }
            highestAverage.displayInfo();

        }



        //===passed  students===
        void passedStudents(Student[]students){
            boolean passedStudent = false;
            for (int i =0; i<students.length;i++){
                if(Objects.equals(students[i].getStatus(), "pass")){
                    students[i].displayInfo();
                    passedStudent=true;
                }
            }
            if(!passedStudent){
                System.out.println("‘No students passed");
            }
        }


        //===Passed & Failed Students===
        void totalPassAndFail(Student[]students){
            int pass =0;
            int fail=0;
            for (int i =0; i<students.length;i++){
                if(Objects.equals(students[i].getStatus(), "pass")){
                    pass++;
                }else {
                    fail++;
                }


            }
            System.out.println("passed Student : "+ pass);
            System.out.println("failed Student : "+ fail);

        }
        //=== The Menu ===
        void theMenu(){
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Display All Students");
            System.out.println("2. Search Student By ID");
            System.out.println("3. Update Student Grades");
            System.out.println("4. Student With Highest Average");
            System.out.println("5. Passed Students");
            System.out.println("6. Total Passed and Failed Students");
            System.out.println("7. Sort Students By Average");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
        }

        //===Sort Students By Average===
        void sortStudentsByAverage(Student[] students){
            for (int i =0; i<students.length-1;i++){
                for (int j =0; j<students.length-1-i;j++){
                    if(students[i].getAverage() <students[i+1].getAverage()){
                        Student temp = students[i];
                        students[i] =students[i+1];
                        students[i+1] =temp;
                    }
                }


            }
           displayAll(students);


        }
    }

