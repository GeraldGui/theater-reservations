package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Tickets {

    public static void main(String[] args) {

        String name;
        String date;
        LocalDate travelDate;

        int tickets;

        Scanner myObj = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        System.out.print("Please enter your name: ");
        name = myObj.nextLine();

        System.out.print("What date ill you be coming (MM/dd/yyyy): ");
        date = myObj.nextLine();

        travelDate = LocalDate.parse(date, formatter);

        System.out.print("How many tickets would you like? ");
        tickets = myObj.nextInt();
        myObj.nextLine();

        System.out.println(tickets + " tickets reserved for " + travelDate + " under " + name);
    }
}
