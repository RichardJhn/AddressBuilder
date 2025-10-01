package com.pluralsight;
import java.util.Scanner;
public class AdressBuilder {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //creating a string builder
        StringBuilder address = new StringBuilder();
        System.out.println("Please provide the following information:");

        //getting info from client
        System.out.println("Full name: ");
        String name = scanner.nextLine();

        System.out.println("Street: ");
        String street = scanner.nextLine();

        System.out.println("City: ");
        String city = scanner.nextLine();

        System.out.println("State: ");
        String state = scanner.nextLine();;

        System.out.println("Zip: ");
        int zip = scanner.nextInt();
        scanner.nextLine();

        //Get Shipping Info
        System.out.println("Shipping street: ");
        String shippingStreet = scanner.nextLine();

        System.out.println("Shipping City: ");
        String shippingCity = scanner.nextLine();

        System.out.println("Shipping State: ");
        String shippingState = scanner.nextLine();

        System.out.println("Shipping Zip: ");
        int shippingZip = scanner.nextInt();

        //appending portion
        //Billing
        address.append("Full name: " + name +"\n\n");
        address.append("Billing Address: \n" + street + "\n");
        address.append(city + ",");
        address.append(" " + state);
        address.append(" " + zip + " \n\n");

        //shipping
        address.append("Shipping Address: \n" + shippingStreet + "\n");
        address.append(shippingCity + ",");
        address.append(shippingState + ", ");
        address.append(shippingZip);

        String myAddress = address.toString();
        System.out.println(myAddress);

    }

}
