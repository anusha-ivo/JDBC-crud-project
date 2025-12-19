package com.internship.main;

import com.internship.dao.*;
import com.internship.model.*;
import com.internship.validation.ValidationUtil;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        InternshipDAO dao = new InternshipDAOImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Apply  2.View  3.Update  4.Delete  5.Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: {
                    InternshipApplication app = new InternshipApplication();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    if (!ValidationUtil.isValidName(name)) {
                        System.out.println("Invalid Name");
                        break;
                    }

                    System.out.print("Enter Experience: ");
                    int exp = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Resume file name (pdf): ");
                    String resume = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    if (!ValidationUtil.isValidExperience(exp)
                            || !ValidationUtil.isValidResume(resume)
                            || !ValidationUtil.isValidEmail(email)) {
                        System.out.println("Invalid Data");
                        break;
                    }

                    app.setName(name);
                    app.setExperience(exp);
                    app.setResume(resume);
                    app.setEmail(email);

                    dao.addApplication(app);
                    break;
                }

                case 2:
                    dao.getAllApplications().forEach(a ->
                            System.out.println(
                                    a.getId() + " | " +
                                            a.getName() + " | " +
                                            a.getExperience() + " | " +
                                            a.getResume() + " | " +
                                            a.getEmail()
                            )
                    );
                    break;

                case 3: {
                    InternshipApplication app = new InternshipApplication();

                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    app.setId(id);

                    System.out.print("New Name: ");
                    String name = sc.nextLine();

                    System.out.print("New Experience: ");
                    int exp = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Resume (pdf): ");
                    String resume = sc.nextLine();

                    System.out.print("New Email: ");
                    String email = sc.nextLine();

                    if (!ValidationUtil.isValidName(name)
                            || !ValidationUtil.isValidExperience(exp)
                            || !ValidationUtil.isValidResume(resume)
                            || !ValidationUtil.isValidEmail(email)) {
                        System.out.println("Invalid Data");
                        break;
                   }

                    app.setName(name);
                    app.setExperience(exp);
                    app.setResume(resume);
                    app.setEmail(email);

                    dao.updateApplication(app);
                    break;
                }

                case 4:
                    System.out.print("Enter ID to delete: ");
                    dao.deleteApplication(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
