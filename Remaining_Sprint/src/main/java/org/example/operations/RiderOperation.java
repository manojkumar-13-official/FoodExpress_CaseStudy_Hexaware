
package org.example.operations;

import org.example.dao.classes.RiderServiceImpl;
import org.example.entity.Rider;

import java.util.List;
import java.util.Scanner;

public class RiderOperation {

    private static RiderServiceImpl service = new RiderServiceImpl();

    public static void performOperation(Scanner sc) {
        boolean flag = true;

        while (flag) {
            System.out.println("---- Rider Operation ----");
            System.out.println("1. Display Rider By Id");
            System.out.println("2. Display All Riders");
            System.out.println("3. Add New Rider");
            System.out.println("4. Update Rider");
            System.out.println("5. Delete Rider");
            System.out.println("6. Exit from the operation");
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Rider Id to fetch : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    Rider rider = service.getRiderById(riderId);

                    if (rider == null) {
                        System.out.println("No Rider Available");
                    } else {
                        System.out.println(stringFormat(rider));
                    }
                }
                case 2 -> {
                    System.out.println("All Rider Records");
                    List<Rider> ridersList = service.getAllRiders();

                    if (ridersList.isEmpty()) {
                        System.out.println("No Riders Available");
                    } else {
                        for (Rider rider : ridersList) {
                            System.out.println(stringFormat(rider));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Rider First Name : ");
                    String firstName = sc.nextLine();

                    System.out.println("Enter Rider Last Name : ");
                    String lastName = sc.nextLine();

                    System.out.println("Enter Vehicle Type : ");
                    String vehicleType = sc.nextLine();

                    System.out.println("Enter Rider Status : ");
                    String status = sc.nextLine();

                    Rider rider = new Rider(firstName, lastName, vehicleType, status);

                    System.out.println(service.addRider(rider));
                }
                case 4 -> {
                    System.out.println("Enter Rider ID : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter First Name : ");
                    String firstName = sc.nextLine();

                    System.out.println("Enter Last Name : ");
                    String lastName = sc.nextLine();

                    System.out.println("Enter Vehicle Type : ");
                    String vehicleType = sc.nextLine();

                    System.out.println("Enter Rider Status : ");
                    String status = sc.nextLine();

                    Rider updateRider = new Rider(riderId, firstName, lastName, vehicleType, status);

                    Rider updated = service.updateRider(updateRider);

                    if (updated != null) {
                        System.out.println("Rider Updated Successfully");
                    } else {
                        System.out.println("Rider Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Rider Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteRider(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Rider Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }

    public static String stringFormat(Rider rider) {
        return String.format(
                "RiderId : %d | FirstName : %s | LastName : %s | VehicleType : %s | Status : %s",
                rider.getRiderId(),
                rider.getFirstName(),
                rider.getLastName(),
                rider.getVehicleType(),
                rider.getStatus()
        );
    }
}
