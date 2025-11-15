import java.util.*;

class AutoTrade {

    public static void listVehicles(List<Vehicles> vehicle) {

        for (int i = 0; i < vehicle.size(); i++) {
            Vehicles temp = vehicle.get(i);
            if (temp.isStatus())
                System.out.println(temp.toString());
        }
    }

    public static void soldVehicles(List<Vehicles> vehicle) {
        {
            for (int i = 0; i < vehicle.size(); i++) {
                Vehicles temp = vehicle.get(i);
                if (!temp.isStatus())
                    System.out.println(temp.toString());
            }
        }
    }

    public static void filterByBrand(List<Vehicles> vehicle, String brand) {
        for (int i = 0; i < vehicle.size(); i++) {
            Vehicles temp = vehicle.get(i);
            if (temp.getModel().equals(brand))
                System.out.println(temp.toString());
        }
    }

    public static void filterByPrice(List<Vehicles> vehicle, double low, double high) {
        for (int i = 0; i < vehicle.size(); i++) {
            Vehicles temp = vehicle.get(i);
            if (temp.getPrice() >= low && temp.getPrice() <= high)
                System.out.println(temp.toString());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Vehicles> vehicle = new ArrayList<>();
        HashMap<String, Vehicles> hm = new HashMap();

        Vehicles temp = new Vehicles(1, "Maruthi", "SUV", "2015", 1000000, 14.3);
        vehicle.add(temp);
        hm.put(temp.getMake(), temp);

        temp = new Vehicles(2, "Audi", "X", "2023", 4000000, 14.3);
        vehicle.add(temp);
        hm.put(temp.getMake(), temp);

        temp = new Vehicles(3, "BMW", "XS", "2019", 3500000, 12.3);
        vehicle.add(temp);
        hm.put(temp.getMake(), temp);

        while (true) {
            System.out.println("Choose an option");
            System.out.println("1. List All vehicles");
            System.out.println("2. Filter vehicles");
            System.out.println("3. Buy vehicles");
            System.out.println("4. Show Sold vehicles");
            System.out.println("5. Exit");
            int n = Integer.parseInt(sc.nextLine());

            switch (n) {
                case 1: {
                    listVehicles(vehicle);
                    break;
                }
                case 2: {
                    System.out.println("    1.Filter by brand");
                    System.out.println("    2.Filter by price range");
                    int filter = Integer.parseInt(sc.nextLine());
                    if (filter == 1) {
                        System.out.println("Enter brand name");
                        String brand = sc.nextLine();
                        System.out.println(hm.get(brand).toString());
                    } else if (filter == 2) {
                        System.out.println("Enter price range");
                        double low = Double.parseDouble(sc.nextLine());
                        double high = Double.parseDouble(sc.nextLine());
                        filterByPrice(vehicle, low, high);

                    } else {
                        System.out.println("    Enter proper choice");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Enter vehicle id to buy");
                    listVehicles(vehicle);
                    int vechileId = Integer.parseInt(sc.nextLine());
                    temp = vehicle.get(vechileId);
                    temp.setStatus(false);
                    System.out.println(temp.toString() + "Buied successfully");
                    break;
                }
                case 4: {
                    System.out.println("Sold Vehicles");
                    soldVehicles(vehicle);
                    break;
                }
                case 5: {
                    System.out.println("Exitting....");
                    return;
                }
                default: {
                    System.out.println("Choose correct option");
                    break;
                }
            }
        }

    }
}