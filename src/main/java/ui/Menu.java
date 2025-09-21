package ui;

import data.access.CarCategoryDataAccess;
import data.access.CarDataAccess;
import data.access.CustomerDataAccess;
import data.access.RentalContractDataAccess;
import model.Car;
import model.CarCategory;
import model.Customer;
import model.RentalContract;
import util.ConsoleInput;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Menu {
    private final ConsoleInput input = new ConsoleInput();
    private final CustomerDataAccess customerDataAccess = new CustomerDataAccess();
    private final CarCategoryDataAccess carCategoryDataAccess = new CarCategoryDataAccess();
    private final CarDataAccess carDataAccess = new CarDataAccess();
    private final RentalContractDataAccess rentalContractDataAccess = new RentalContractDataAccess();


    // the menu method
    public void run() {
        while (true) {
            System.out.println("\n===== CAR RENTAL MENU =====");
            System.out.println("1) List customers");
            System.out.println("2) Add customer");
            System.out.println("3) Update customer");
            System.out.println("4) Delete customer");
            System.out.println("5) List rental contracts");
            System.out.println("6) Add rental contract");
            System.out.println("7) Update rental contract (dates/end km/max km)");
            System.out.println("8) Delete rental contract");
            System.out.println("9) List cars");
            System.out.println("10) List car categories");
            System.out.println("0) Exit");
            int choice = input.intValue("Choose: ");
            switch (choice) {
                case 1 -> listCustomers();
                case 2 -> addCustomer();
                case 3 -> updateCustomer();
                case 4 -> deleteCustomer();
                case 5 -> listRentals();
                case 6 -> addRental();
                case 7 -> updateRental();
                case 8 -> deleteRental();
                case 9 -> listCars();
                case 10 -> listCategories();
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Unknown choice");
            }
        }
    }

    // shows list of customers
    private void listCustomers() {
        List<Customer> all = customerDataAccess.findAll();
        System.out.println("\nCustomers (" + all.size() + "):");
        all.forEach(System.out::println);
    }


    // add new customer
    private void addCustomer() {
        String fn = input.line("First name: ");
        String ln = input.line("Last name: ");
        String addr = input.line("Address: ");
        int zip = input.intValue("ZIP: ");
        String city = input.line("City: ");
        String mobile = input.line("Mobile phone: ");
        String phone = input.line("Phone (optional): ");
        if (phone.isBlank()) phone = null;
        String email = input.line("Email (optional): ");
        if (email.isBlank()) email = null;
        String licence = input.line("Driver licence number: ");
        LocalDate since = input.date("Driver since date");
        Customer cu = new Customer(null, fn, ln, addr, zip, city, mobile, phone, email, licence, since);
        Integer id = customerDataAccess.insert(cu);
        System.out.println(id != null ? "Inserted customer with id " + id : "Insert failed");
    }

    // update customer information
    private void updateCustomer() {
        int id = input.intValue("Customer id to update: ");
        Customer existing = customerDataAccess.findById(id);
        if (existing == null) {
            System.out.println("Not found");
            return;
        }
        String fn = input.line("First name (" + existing.getFirstName() + "): ");
        if (fn.isBlank()) fn = existing.getFirstName();
        String ln = input.line("Last name (" + existing.getLastName() + "): ");
        if (ln.isBlank()) ln = existing.getLastName();
        String addr = input.line("Address (" + existing.getAddress() + "): ");
        if (addr.isBlank()) addr = existing.getAddress();
        int zip = Integer.parseInt(input.line("ZIP (" + existing.getZip() + "): ").isBlank() ? String.valueOf(existing.getZip()) : input.line(""));
        String city = input.line("City (" + existing.getCity() + "): ");
        if (city.isBlank()) city = existing.getCity();
        String mobile = input.line("Mobile (" + existing.getMobilePhone() + "): ");
        if (mobile.isBlank()) mobile = existing.getMobilePhone();
        String phone = input.line("Phone (" + (existing.getPhone() == null ? "-" : existing.getPhone()) + "): ");
        if (phone.isBlank()) phone = existing.getPhone();
        String email = input.line("Email (" + (existing.getEmail() == null ? "-" : existing.getEmail()) + "): ");
        if (email.isBlank()) email = existing.getEmail();
        String licence = input.line("Licence (" + existing.getDriverLicenceNumber() + "): ");
        if (licence.isBlank()) licence = existing.getDriverLicenceNumber();
        LocalDate since = existing.getDriverSinceDate();
        String sinceStr = input.line("Driver since (" + since + ") yyyy-MM-dd (blank keep): ");
        if (!sinceStr.isBlank()) since = LocalDate.parse(sinceStr);
        Customer updated = new Customer(id, fn, ln, addr, zip, city, mobile, phone, email, licence, since);
        System.out.println(customerDataAccess.update(updated) ? "Updated." : "Update failed");
    }


    // delete a customer
    private void deleteCustomer() {
        int id = input.intValue("Customer id to delete: ");
        System.out.println(customerDataAccess.delete(id) ? "Deleted." : "Delete failed (maybe referenced by a rental).");
    }


    // shows all car contracts
    private void listRentals() {
        List<RentalContract> all = rentalContractDataAccess.findAll();
        System.out.println("\nRentals (" + all.size() + "):");
        all.forEach(System.out::println);
    }


    // add a new rental contract
    private void addRental() {
        LocalDateTime from = input.dateTime("From");
        LocalDateTime to = input.dateTime("To");
        int maxKm = input.intValue("Max km allowed: ");
        int startKm = input.intValue("Start odometer km: ");
        Integer endKm = input.intOrNull("End odometer km");
        int customerId = input.intValue("Customer id: ");
        int carId = input.intValue("Car id: ");
        RentalContract rc = new RentalContract(null, from, to, maxKm, startKm, endKm, customerId, carId);
        Integer id = rentalContractDataAccess.insert(rc);
        System.out.println(id != null ? "Inserted rental id " + id : "Insert failed");
    }

    // update rental contract information
    private void updateRental() {
        int id = input.intValue("Rental id: ");
        LocalDateTime from = input.dateTime("New From");
        LocalDateTime to = input.dateTime("New To");
        Integer endKm = input.intOrNull("New End odometer km");
        int maxKm = input.intValue("New Max km allowed: ");
        System.out.println(rentalContractDataAccess.updateEndKmAndDates(id, endKm, from, to, maxKm) ? "Updated." : "Update failed");
    }


    // delete a rental contract
    private void deleteRental() {
        int id = input.intValue("Rental id to delete: ");
        System.out.println(rentalContractDataAccess.delete(id) ? "Deleted." : "Delete failed.");
    }


    // shows all cars
    private void listCars() {
        List<Car> all = carDataAccess.findAll();
        System.out.println("\nCars (" + all.size() + "):");
        all.forEach(System.out::println);
    }


    // shows all car categories
    private void listCategories() {
        List<CarCategory> all = carCategoryDataAccess.findAll();
        System.out.println("\nCar Categories (" + all.size() + "):");
        all.forEach(System.out::println);
    }
}