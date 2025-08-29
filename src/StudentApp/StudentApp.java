package StudentApp;

import java.util.Scanner;

public class StudentApp {
    public static void main(String[] var0) throws InterruptedException {
        StudentsDAO var1 = new StudentsDAO();
        ResultsDAO var2 = new ResultsDAO();
        System.out.println("*********************|| STUDENT MANAGEMENT SYSTEM ||*********************");

        while (true) {
            System.out.println("PRESS 1--> ENTER STUDENT INFORMATION:-");
            System.out.println("PRESS 2--> SEARCH STUDENT:-");
            System.out.println("PRESS 3--> SHOW ALL STUDENT:-");
            System.out.println("PRESS 4--> ENTER STUDENT SCORE:-");
            System.out.println("PRESS 5--> SHOW RESULT....");
            System.out.println("PRESS 6--> EXIT");
            System.out.println("|| ENTER YOUR CHOICE||-->");
            Scanner var3 = new Scanner(System.in);
            int var4 = 0;

            try {
                var4 = var3.nextInt();
            } catch (Exception var17) {
                throw new RuntimeException("Invalid Input by use.....");
            }

            switch (var4) {
                case 1:
                    System.out.println("Enter Your ROLL_NUMBER->>>");
                    int var19 = var3.nextInt();
                    var3.nextLine();
                    System.out.println(" Enter Your Name  ->>>");
                    String var6 = var3.nextLine();
                    System.out.println("Enter YOUR COURSE--->>");
                    String var7 = var3.nextLine();
                    System.out.println("Enter YOUR Email---->>");
                    String var8 = var3.nextLine();
                    Students var9 = new Students(var19, var6, var7, var8);
                    var1.insertStudent(var9);
                    break;
                case 2:
                    System.out.println("Enter the Student roll_number:- ");
                    int var10 = var3.nextInt();
                    var1.showstudent(var10);
                    break;
                case 3:
                    var1.showallstudent();
                    break;
                case 4:
                    System.out.println("Enter Your roll_number:--");
                    int var5 = var3.nextInt();
                    System.out.println("Enter your MAths SCORE:--");
                    float var11 = var3.nextFloat();
                    System.out.println("Enter your Physics SCORE:--");
                    float var12 = var3.nextFloat();
                    System.out.println("Enter your Chemistry SCORE:--");
                    float var13 = var3.nextFloat();
                    Results var14 = new Results(var5, var11, var12, var13);
                    var2.Insertresult(var14);
                    break;
                case 5:
                    System.out.println("Enter YOUR ROLL_NUMBER-->");
                    int var15 = var3.nextInt();
                    var2.Viewresult(var15);
                    break;
                case 6:
                    System.out.print("Exiting");

                    for (int var16 = 0; var16 < 6; ++var16) {
                        Thread.sleep(500L);
                        System.out.print(".");
                    }
                    System.out.println();
                    break;
                default:
                    System.out.println("INVALID CHOICE TRY AGAIN....");
            }
        }
    }
}

