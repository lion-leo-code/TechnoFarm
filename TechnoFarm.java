import java.util.*;
import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TechnoFarm {

    // state
    double total = 0.0;
    boolean OpenRestaurant = false, OpenShop = false;
    boolean checkoutRequested = false; // true only if user chooses checkout (main menu 9)
    boolean isAdmin = false;

    // restaurant items
    String[] vegstarters = new String[500], nonvegstarters = new String[500];
    String[] desserts = new String[500], chinesemains = new String[500];
    int vegCount = 0, nonvegCount = 0, dessertCount = 0, chineCount = 0;

    // shop storage (arrays)
    String[] shopItems = new String[2000], shopSections = new String[2000];
    int shopCount = 0;

    // totals for restaurant
    int tamt = 0, tamt1 = 0, tamt2 = 0;

    // Scanner input
    Scanner sc = new Scanner(System.in);

    // Opening screen information
    String projectName = "TechnoFarm";
    String programmer = "Akshay Banga";
    String className = "XI-F";
    String rollNo = "05";

    // Special code for admin access
    final String adminCode = "TF-ADMIN-11";

    // Menus (updated names / spelling)
    String[][] MENU_FROZEN_MEATS = {
            {"1", "Chicken - 200gm", "200"},
            {"2", "Fish - 200gm", "250"},
            {"3", "Lamb - 200gm", "300"}
        };

    String[][] MENU_FROZEN_DAIRY = {
            {"1", "Curd - 250gm", "50"},
            {"2", "Paneer - 250gm", "100"},
            {"3", "Milk - 500ml", "30"}
        };

    String[][] MENU_GRAINS_PULSES = {
            {"1", "Masoor Dal - 500gm", "80"},
            {"2", "Urad Dal - 500gm", "56"},
            {"3", "Rajma/Chhole - 500gm", "100"}
        };

    String[][] MENU_GRAINS_RICE = {
            {"1", "Basmati Rice - 500gm", "50"},
            {"2", "White Rice - 500gm", "87"},
            {"3", "Brown Rice - 500gm", "132"}
        };

    String[][] MENU_GRAINS_OTHERS = {
            {"1", "Sabudana - 500gm", "187"},
            {"2", "Vermicelli - 180gm", "32"},
            {"3", "Ragi - 500gm", "18"}
        };

    String[][] MENU_SAUCES_MAIN = {
            {"1", "Tomato Ketchup - 900gm", "216"},
            {"2", "Salad Dressing - 500gm", "155"},
            {"3", "Others", "-"}
        };

    String[][] MENU_SAUCES_OTHERS = {
            {"1", "Soy Sauce - 750gm", "83"},
            {"2", "Italian Sauce - 450gm", "135"},
            {"3", "Sweet Syrup - 500ml", "370"}
        };

    String[][] MENU_POWDERS = {
            {"1", "Meal Mixes", "70"},
            {"2", "Spice Powders", "50"}
        };

    String[][] MENU_MISC_MAIN = {
            {"1", "Packaged Food", "15"},
            {"2", "Drinks", "-"}
        };

    String[][] MENU_MISC_DRINKS = {
            {"1", "Aerated Drinks - 100ml", "20"},
            {"2", "Other Drinks - 100ml", "30"}
        };

    String[][] MENU_SOFAS = {
            {"1", "3-Seater Sofa - Grey", "15000"},
            {"2", "3-Seater Sofa - Blue", "20000"},
            {"3", "3-Seater Sofa - Green", "27000"}
        };

    // Recliner menus by material first, then color
    String[][] MENU_RECLINER_MATERIAL = {
            {"1", "Felt", "15000-20000"},
            {"2", "Leather", "20000-25000"}
        };

    // prices are organized by [materialIndex][colorIndex]
    int[][] RECLINER_PRICES = {
            {15000, 17000, 20000},
            {20000, 23000, 25000}
        };

    String[][] RECLINER_COLOURS = {
            {"Brown", "15000 (+5000 - leather)"},
            {"Dark Blue", "17000 (+5000 - leather)"},
            {"Olive Green", "20000 (+5000 - leather)"}};

    String[][] MENU_KITCHEN_APPLIANCES = {
            {"1", "Blender", "2000"},
            {"2", "Dishwasher", "35000"},
            {"3", "Chimney", "7000"},
            {"4", "Water Purifier", "8000"},
            {"5", "Roomba", "30000"}
        };

    String[][] MENU_KITCHEN_UTENSILS = {
            {"1", "Silver cutlery set", "2500"},
            {"2", "10 x Ceramic dish set", "5500"}
        };

    // restaurant menus
    String[][] MENU_VEG_STARTERS = {
            {"1", "Paneer Tikka", "110"},
            {"2", "Veg Seekh Kebab", "110"},
            {"3", "Hara Bhara Kebab", "110"},
            {"4", "Shanghai Spring Roll", "150"},
            {"5", "American Corn Ball", "150"},
            {"6", "Crispy American Corn", "140"},
            {"7", "Crispy Baby Corn", "140"},
            {"8", "Crispy Mushroom", "120"},
            {"9", "Crispy Chilly Potato", "120"},
            {"10", "Crispy Chilly Chana", "150"}
        };

    String[][] MENU_NONVEG_STARTERS = {
            {"1", "Chicken Tikka", "170"},
            {"2", "Murg Reshmi Kebab", "170"},
            {"3", "Murg Chilli Kebab", "160"},
            {"4", "Chicken Seekh Kebab", "180"},
            {"5", "Tangdi Kebab", "180"},
            {"6", "Murg Tandoori", "190"},
            {"7", "Fish Ajwani Tikka", "190"},
            {"8", "Chilli Chicken", "160"},
            {"9", "Drums of Heaven", "180"},
            {"10", "Shanghai Chicken", "180"}
        };

    String[][] MENU_VEG_MAINS = {
            {"1", "Shahi Paneer", "180"},
            {"2", "Navratan Korma", "180"},
            {"3", "Kadahi Paneer", "150"},
            {"4", "Malai Kofta", "140"},
            {"5", "Kadahi Vegetable", "140"},
            {"6", "Boondi Raita", "140"},
            {"7", "Shabnam Curry", "150"},
            {"8", "Makai Corn Palak", "150"},
            {"9", "Veg Pulao", "110"},
            {"10", "Kashmiri Pulao", "140"},
            {"11", "Stuffed Kulcha", "60"}
        };

    String[][] MENU_ROTI = {
            {"1", "Plain Roti", "10"},
            {"2", "Butter Roti", "15"},
            {"3", "Stuffed Roti", "25"},
            {"4", "Plain Naan", "30"},
            {"5", "Garlic Naan", "40"},
            {"6", "Cheese Naan", "60"},
            {"7", "Lachha Paratha", "45"},
            {"8", "Pudina (Mint) Paratha", "45"}
        };

    String[][] MENU_NONVEG_MAINS = {
            {"1", "Chicken Tikka Masala", "180"},
            {"2", "Chicken Tikka Labadar", "180"},
            {"3", "Chicken Bharta", "150"},
            {"4", "Kadahi Chicken", "160"},
            {"5", "Mughlai Chicken", "160"},
            {"6", "Murg Navratan Korma", "160"},
            {"7", "Chicken Do Pyaza", "170"},
            {"8", "Murg Masallam", "170"},
            {"9", "Mutton Rogan Josh", "190"},
            {"10", "Prawn Malai Curry", "190"},
            {"11", "Fish Sarsowala", "140"},
            {"12", "Fish Dhaniawala", "160"}
        };

    String[][] MENU_CHINESE = {
            {"1", "Schezwan Fried Rice", "240"},
            {"2", "Schezwan Chicken", "280"},
            {"3", "Chilly Chicken", "280"},
            {"4", "Chicken Noodle", "210"},
            {"5", "Veg. Hakka Noodle", "210"},
            {"6", "Chicken Manchurian", "190"},
            {"7", "Paneer Manchurian", "190"},
            {"8", "Chilly Paneer", "190"},
            {"9", "Shanghai Fried Rice", "240"},
            {"10", "Veg. Fried Rice", "210"},
            {"11", "Chicken Fried Rice", "210"},
            {"12", "Kimchi Rice Veg.", "210"}
        };

    String[][] MENU_DESSERTS = {
            {"1", "Pineapple Upside-Down", "110"},
            {"2", "Chocolate Ice-Cream", "110"},
            {"3", "Chocolate Walnut Brownie", "90"},
            {"4", "Chocolate Doughnut", "90"},
            {"5", "Blueberry Cheese-cake", "200"},
            {"6", "Mocha Mud-Pie", "90"},
            {"7", "Black Forest", "90"},
            {"8", "Choco-lava Cake", "80"},
            {"9", "Chocolate Soufflé", "500"},
            {"10", "Banoffe Pie", "200"}
        };

    // write menu file
    void writeMenuToFile(String filename, String[][] menu) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            if (menu == null) {
                pw.println("No menu");
                pw.flush();
                pw.close();
                return;
            }

            pw.println("SR\tITEM\t\t\t\tPRICE (Rs.  )");
            for (int i = 0; i < menu.length; i++) {
                String[] row = menu[i];
                if (row == null) {
                    // Stop writing at the first null entry, effectively "deleting" it and subsequent items
                    break;
                }
                String sr = row[0];
                String item = (row.length > 1)? row[1]:"";
                String price = (row.length > 2)? row[2]:"";
                pw.println(sr + "\t" + item + "\t\t\t" + price);
            }
            pw.flush();
            pw.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }

    // write bill file
    void writeBillToFile(String filename, String content) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            pw.print(content);
            pw.flush();
            pw.close();
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }

    // read menu file
    void readMenuFromFile(String filename) {
        System.out.println();
        System.out.println("============Printing============");
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            System.out.println("Menu file not found. Please ensure admin has created it.");
        }

        System.out.println("0\tExit Section");
        System.out.println("================================");
        System.out.println();
    }

    // export menus at startup
    void exportAllMenus() {
        writeMenuToFile("MENU_FROZEN_MEATS.txt", MENU_FROZEN_MEATS);
        writeMenuToFile("MENU_FROZEN_DAIRY.txt", MENU_FROZEN_DAIRY);
        writeMenuToFile("MENU_GRAINS_PULSES.txt", MENU_GRAINS_PULSES);
        writeMenuToFile("MENU_GRAINS_RICE.txt", MENU_GRAINS_RICE);
        writeMenuToFile("MENU_GRAINS_OTHERS. txt", MENU_GRAINS_OTHERS);
        writeMenuToFile("MENU_SAUCES_MAIN.txt", MENU_SAUCES_MAIN);
        writeMenuToFile("MENU_SAUCES_OTHERS. txt", MENU_SAUCES_OTHERS);
        writeMenuToFile("MENU_POWDERS. txt", MENU_POWDERS);
        writeMenuToFile("MENU_MISC_MAIN.txt", MENU_MISC_MAIN);
        writeMenuToFile("MENU_MISC_DRINKS.txt", MENU_MISC_DRINKS);

        writeMenuToFile("MENU_SOFAS.txt", MENU_SOFAS);
        writeMenuToFile("MENU_RECLINER_MATERIAL.txt", MENU_RECLINER_MATERIAL);
        writeMenuToFile("MENU_KITCHEN_APPLIANCES.txt", MENU_KITCHEN_APPLIANCES);
        writeMenuToFile("MENU_KITCHEN_UTENSILS.txt", MENU_KITCHEN_UTENSILS);

        writeMenuToFile("MENU_VEG_STARTERS. txt", MENU_VEG_STARTERS);
        writeMenuToFile("MENU_NONVEG_STARTERS. txt", MENU_NONVEG_STARTERS);
        writeMenuToFile("MENU_VEG_MAINS.txt", MENU_VEG_MAINS);
        writeMenuToFile("MENU_ROTI.txt", MENU_ROTI);
        writeMenuToFile("MENU_NONVEG_MAINS.txt", MENU_NONVEG_MAINS);
        writeMenuToFile("MENU_CHINESE.txt", MENU_CHINESE);
        writeMenuToFile("MENU_DESSERTS.txt", MENU_DESSERTS);
    }

    // loading animation
    void realisticDelay() {
        try {
            System.out.print("\nLoading. ");
            System.out.flush();
            Thread.sleep(250);

            System.out.print("Loading.. ");
            System.out.flush();
            Thread.sleep(100);

            System.out.print("Loading... ");
            System.out.flush();
            Thread.sleep(120);

            System.out.println("\n");
        }
        catch (InterruptedException e) {
        }
    }

    // print array items
    void printFoodItems(String[] arr, int count) {
        for (int i = 0; i < count; i++) {
            if (arr[i] != null) {
                System.out.println("\t" + arr[i]);
            }
        }
    }

    // add shop item to arrays
    void addShopItem(String section, String itemName, int amount) {
        if (shopCount < shopItems.length) {
            shopItems[shopCount] = itemName + " \tRs.  " + amount;
            shopSections[shopCount] = section;
            shopCount++;
            OpenShop = true; // mark shop open when an item is actually added
        }
    }

    // yes check
    boolean isYes(String s) {
        if (s == null) {
            return false;
        }

        return s.equalsIgnoreCase("Y");
    }

    // no check
    boolean isNo(String s) {
        if (s == null) {
            return false;
        }

        return s.equalsIgnoreCase("N");
    }

    // main flow
    void run() {
        // Display opening screen
        displayOpeningScreen();

        // Check for admin access
        checkAdminAccess();

        // create menu files
        exportAllMenus();

        // main UI loop: continue until user explicitly checks out (selects 9 at main menu)
        while (true) {
            System.out.println("\n\n");
            System.out.println("Welcome to TechnoFarm");
            System.out.println("What would you like to buy today?");
            System.out.println("1: Groceries");
            System.out.println("2: Furniture + Kitchen");
            System.out.println("3: Clothing");
            System.out.println("4: Restaurant");
            if (isAdmin) {
                System.out.println("5: Admin Menu");
            }

            System.out.println("Press 9 to proceed to check-out");
            System.out.print("Enter choice: ");
            int floor;

            try {
                floor = sc.nextInt();
            }
            catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Invalid input. Try again.");
                continue;
            }

            if (floor == 9) {
                checkoutRequested = true;
                break;
            }

            realisticDelay();

            switch (floor) {
                    // groceries
                case 1: {
                        String groceryyn = "Y";
                        System.out.println("Welcome customer!");
                        while (isYes(groceryyn)) {
                            System.out.println();
                            System.out.println("GROCERIES - select a section:");
                            System.out.println("1: FROZEN");
                            System.out.println("2: GRAINS");
                            System.out.println("3: SAUCES");
                            System.out.println("4: POWDERS/MIXES");
                            System.out.println("5: MISCELLANEOUS");
                            System.out.println("6: VEGETABLES & FRUITS");
                            System.out.println("Press 0 to exit Groceries section");
                            int GroceryChoice = sc.nextInt();

                            realisticDelay();

                            switch (GroceryChoice) {
                                case 1: {
                                        System.out.println("FROZEN");
                                        System.out.println("1: Cold cut meats");
                                        System.out.println("2: Dairy");
                                        System.out.println("0: Exit Section");
                                        int GroceryFrozenChoice = sc.nextInt();

                                        if (GroceryFrozenChoice == 0) {
                                            break;
                                        }

                                        if (GroceryFrozenChoice == 1) {
                                            String myn = "Y";
                                            while (isYes(myn)) {
                                                System.out.println();
                                                System.out.println("Please choose a meat:");
                                                readMenuFromFile("MENU_FROZEN_MEATS.txt");
                                                System.out.print("Enter choice number or 0 to exit section: ");
                                                int choice = sc.nextInt();

                                                if (choice == 0) {
                                                    myn = "N";
                                                    continue;
                                                }

                                                int price = getPriceFromMenu(MENU_FROZEN_MEATS, choice);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                System.out.print("Enter quantity: ");
                                                int qty = sc.nextInt();
                                                int lineAmt = qty * price;
                                                total += lineAmt;
                                                addShopItem("Groceries - Frozen - Meats", MENU_FROZEN_MEATS[choice - 1][1] + " x" + qty, lineAmt);
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                myn = sc.next();
                                            }
                                        }
                                        else if (GroceryFrozenChoice == 2) {
                                            String dyn = "Y";
                                            while (isYes(dyn)) {
                                                System.out.println();
                                                System.out.println("Please choose what you want to buy:");
                                                readMenuFromFile("MENU_FROZEN_DAIRY.txt");
                                                System.out.print("Enter choice number or 0 to exit section: ");
                                                int choice = sc.nextInt();

                                                if (choice == 0) {
                                                    dyn = "N";
                                                    continue;
                                                }

                                                int price = getPriceFromMenu(MENU_FROZEN_DAIRY, choice);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                System.out.print("Enter quantity: ");
                                                int qty = sc.nextInt();
                                                int lineAmt = qty * price;
                                                total += lineAmt;
                                               
                                                addShopItem("Groceries - Frozen - Dairy", MENU_FROZEN_DAIRY[choice - 1][1] + " x" + qty, lineAmt); // Changed section name
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                dyn = sc.next();
                                            }
                                        }
                                        else {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                        }
                                        break;
                                    }

                                case 2: {
                                        System.out.println("GRAINS");
                                        System.out.println("1: Pulses");
                                        System.out.println("2: Rice");
                                        System.out.println("3: Grains");
                                        System.out.println("0: Exit Section");
                                        int GroceryGrainChoice = sc.nextInt();

                                        if (GroceryGrainChoice == 0) {
                                            break;
                                        }

                                        switch (GroceryGrainChoice) {
                                            case 1: {
                                                    String pyn = "Y";
                                                    while (isYes(pyn)) {
                                                        System.out.println();
                                                        System.out.println("Please choose type of pulses:");
                                                        readMenuFromFile("MENU_GRAINS_PULSES.txt");
                                                        System.out.print("Enter choice number or 0 to exit section: ");
                                                        int choice = sc.nextInt();

                                                        if (choice == 0) {
                                                            pyn = "N";
                                                            continue;
                                                        }

                                                        int price = getPriceFromMenu(MENU_GRAINS_PULSES, choice);
                                                        if (price == -1) {
                                                            System.out.println("ERROR");
                                                            realisticDelay();
                                                            continue;
                                                        }

                                                        System.out.print("Enter quantity: ");
                                                        int qty = sc.nextInt();
                                                        int lineAmt = qty * price;
                                                        total += lineAmt;
                                                       
                                                        addShopItem("Groceries - Grains - Pulses", MENU_GRAINS_PULSES[choice - 1][1] + " x" + qty, lineAmt);
                                                        System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                        pyn = sc.next();
                                                    }
                                                    break;
                                                }

                                            case 2: {
                                                    String ryn = "Y";
                                                    while (isYes(ryn)) {
                                                        System.out.println();
                                                        System.out.println("Please choose type of rice:");
                                                        readMenuFromFile("MENU_GRAINS_RICE.txt");
                                                        System.out.print("Enter choice number or 0 to exit section: ");
                                                        int choice = sc.nextInt();

                                                        if (choice == 0) {
                                                            ryn = "N";
                                                            continue;
                                                        }

                                                        int price = getPriceFromMenu(MENU_GRAINS_RICE, choice);
                                                        if (price == -1) {
                                                            System.out.println("ERROR");
                                                            realisticDelay();
                                                            continue;
                                                        }

                                                        System.out.print("Enter quantity: ");
                                                        int qty = sc.nextInt();
                                                        int lineAmt = qty * price;
                                                        total += lineAmt;
                                                       
                                                        addShopItem("Groceries - Grains - Rice", MENU_GRAINS_RICE[choice - 1][1] + " x" + qty, lineAmt);
                                                        System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                        ryn = sc.next();
                                                    }
                                                    break;
                                                }

                                            case 3: {
                                                    String gyn = "Y";
                                                    while (isYes(gyn)) {
                                                        System.out.println();
                                                        System.out.println("Please choose type of grain:");
                                                        readMenuFromFile("MENU_GRAINS_OTHERS. txt");
                                                        System.out.print("Enter choice number or 0 to exit section: ");
                                                        int choice = sc.nextInt();

                                                        if (choice == 0) {
                                                            gyn = "N";
                                                            continue;
                                                        }

                                                        int price = getPriceFromMenu(MENU_GRAINS_OTHERS, choice);
                                                        if (price == -1) {
                                                            System.out.println("ERROR");
                                                            realisticDelay();
                                                            continue;
                                                        }

                                                        System.out.print("Enter quantity: ");
                                                        int qty = sc.nextInt();
                                                        int lineAmt = qty * price;
                                                        total += lineAmt;
                                                       
                                                        addShopItem("Groceries - Grains - Others", MENU_GRAINS_OTHERS[choice - 1][1] + " x" + qty, lineAmt);
                                                        System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                        gyn = sc.next();
                                                    }
                                                    break;
                                                }

                                            default:
                                                System.out.println("ERROR");
                                                realisticDelay();
                                        }
                                        break;
                                    }

                                case 3: {
                                        System.out.println("SAUCES");
                                        boolean stayInSauces = true;
                                        while (stayInSauces) {
                                            readMenuFromFile("MENU_SAUCES_MAIN.txt");
                                            System.out.print("Enter choice number or 0 to exit section: ");
                                            int choice = sc.nextInt();

                                            if (choice == 0) {
                                                break;
                                            }

                                            if (choice == 1 || choice == 2) {
                                                int price = getPriceFromMenu(MENU_SAUCES_MAIN, choice);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }
                                                System.out.print("Enter quantity: ");
                                                int qty = sc.nextInt();
                                                int lineAmt = qty * price;
                                                total += lineAmt;
                                                addShopItem("Groceries - Sauces", MENU_SAUCES_MAIN[choice - 1][1] + " x" + qty, lineAmt);
                                                System.out.print("Enter 'Y' to stay in Sauces menu or 'N' to exit Sauces: ");
                                                String syn = sc.next();
                                                if (isYes(syn)) {
                                                    stayInSauces = true;
                                                }
                                                else {
                                                    stayInSauces = false;
                                                }
                                            }
                                            else if (choice == 3) {
                                                String syn = "Y";
                                                while (isYes(syn)) {
                                                    System.out.println();
                                                    System.out.println("Please choose type of sauce:");
                                                    readMenuFromFile("MENU_SAUCES_OTHERS. txt");
                                                    System.out.print("Enter choice number or 0 to exit section: ");
                                                    int ch2 = sc.nextInt();

                                                    if (ch2 == 0) {
                                                        syn = "N";
                                                        continue;
                                                    }

                                                    int price = getPriceFromMenu(MENU_SAUCES_OTHERS, ch2);
                                                    if (price == -1) {
                                                        System.out.println("ERROR");
                                                        realisticDelay();
                                                        continue;
                                                    }

                                                    System.out.print("Enter quantity: ");
                                                    int qty = sc.nextInt();
                                                    int lineAmt = qty * price;
                                                    total += lineAmt;
                                                    addShopItem("Groceries - Sauces - Others", MENU_SAUCES_OTHERS[ch2 - 1][1] + " x" + qty, lineAmt);
                                                    System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                    syn = sc.next();
                                                }
                                            }
                                            else {
                                                System.out.println("ERROR");
                                                realisticDelay();
                                            }
                                        }
                                        break;
                                    }

                                case 4: {
                                        System.out.println("POWDERS/MIXES");
                                        readMenuFromFile("MENU_POWDERs. txt");
                                        System.out.print("Enter choice number or 0 to exit section: ");
                                        int choice = sc.nextInt();

                                        if (choice == 0) {
                                            break;
                                        }

                                        int price = getPriceFromMenu(MENU_POWDERS, choice);
                                        if (price == -1) {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                            break;
                                        }

                                        System.out.print("Enter quantity: ");
                                        int qty = sc.nextInt();
                                        int lineAmt = qty * price;
                                        total += lineAmt;
                                        addShopItem("Groceries - Powders/Mixes", MENU_POWDERS[choice - 1][1] + " x" + qty, lineAmt);
                                        System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                        String powderyn = sc.next();
                                        break;
                                    }

                                case 5: {
                                        System.out.println("MISCELLANEOUS");
                                        readMenuFromFile("MENU_MISC_MAIN.txt");
                                        System.out.print("Enter choice number or 0 to exit section: ");
                                        int choice = sc.nextInt();

                                        if (choice == 0) {
                                            break;
                                        }

                                        if (choice == 1) {
                                            int price = getPriceFromMenu(MENU_MISC_MAIN, 1);
                                            if (price == -1) {
                                                System.out.println("ERROR");
                                                realisticDelay();
                                                break;
                                            }
                                            System.out.print("Enter quantity: ");
                                            int qty = sc.nextInt();
                                            int lineAmt = qty * price;
                                            total += lineAmt;
                                            addShopItem("Groceries - Misc", MENU_MISC_MAIN[0][1] + " x" + qty, lineAmt);
                                            System.out.print("Enter 'Y' to stay in Misc or 'N' to exit Misc: ");
                                            String miscyn = sc.next();
                                        }
                                        else if (choice == 2) {
                                            String dynk = "Y";
                                            while (isYes(dynk)) {
                                                System.out.println();
                                                System.out.println("Please choose type of drink:");
                                                readMenuFromFile("MENU_MISC_DRINKS.txt");
                                                System.out.print("Enter choice number or 0 to exit section: ");
                                                int ch2 = sc.nextInt();

                                                if (ch2 == 0) {
                                                    dynk = "N";
                                                    continue;
                                                }

                                                int price = getPriceFromMenu(MENU_MISC_DRINKS, ch2);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                System.out.print("Enter quantity: ");
                                                int qty = sc.nextInt();
                                                int lineAmt = qty * price;
                                                total += lineAmt;
                                               
                                                addShopItem("Groceries - Drinks", MENU_MISC_DRINKS[ch2 - 1][1] + " x" + qty, lineAmt);
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                dynk = sc.next();
                                            }
                                        }
                                        else {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                        }
                                        break;
                                    }

                                case 6: {
                                        System.out.println("VEGETABLES & FRUITS");
                                        System.out.println("---OUT--OF--STOCK---");
                                        System.out.println("Please visit the nearest BRANDED outlet to shop for fresh farm produce");
                                        System.out.println();
                                        System.out.println("Enter 1 to exit");
                                        int VegetableChoice = sc.nextInt();

                                        if (VegetableChoice == 1) {
                                            System.out.println("Thank you!");
                                        }
                                        else {
                                            System.out.println("ERROR");
                                        }
                                        break;
                                    }

                                case 0:
                                    groceryyn = "N";
                                    break;

                                default:
                                    System.out.println("ERROR");
                                    realisticDelay();
                            }
                        }
                        break;
                    }

                    // furniture + kitchen
                case 2: {
                        System.out.println("Welcome customer!");
                        String furniturekitchenyn = "Y";
                        while (isYes(furniturekitchenyn)) {
                            System.out.println();
                            System.out.println("1 - SOFAS");
                            System.out.println("2 - CHAIRS/RECLINERS");
                            System.out.println("3 - TABLES/BEDS");
                            System.out.println("4 - KITCHEN");
                            System.out.println("Press 0 to exit section");
                            int FurnitureChoice = sc.nextInt();

                            realisticDelay();

                            switch (FurnitureChoice) {
                                case 1: {
                                        System.out.println("SOFAS");
                                        System.out.println("Oops! Only 3-seater sofas in stock");
                                        readMenuFromFile("MENU_SOFAS.txt");
                                        System.out.print("Enter choice number or 0 to exit section: ");
                                        int choice = sc.nextInt();

                                        if (choice == 0) {
                                            break;
                                        }

                                        int price = getPriceFromMenu(MENU_SOFAS, choice);
                                        if (price == -1) {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                            break;
                                        }

                                        total += price;
                                        addShopItem("Furniture - Sofas", MENU_SOFAS[choice - 1][1], price);
                                        System.out.print("Enter 'Y' to stay in Sofas or 'N' to exit to main menu: ");
                                        String sofaStay = sc.next();
                                        if (isYes(sofaStay)) {
                                            furniturekitchenyn = "Y";
                                        }
                                        else {
                                            furniturekitchenyn = "N";
                                        }
                                        break;
                                    }

                                case 2: {
                                        System.out.println("CHAIRS/RECLINERS");
                                        System.out.println("Please choose:");
                                        System.out.println("1 - Chairs");
                                        System.out.println("2 - Recliners");
                                        System.out.println("0 - Exit Section");
                                        int FurnitureChairsReclinersChoice = sc.nextInt();

                                        if (FurnitureChairsReclinersChoice == 0) {
                                            break;
                                        }

                                        if (FurnitureChairsReclinersChoice == 1) {
                                            System.out.println("Please choose a type of chair:");
                                            System.out.println("---OUT--OF--STOCK---");
                                            System.out.println("Redirecting...");
                                            realisticDelay();
                                            break;
                                        }
                                        else if (FurnitureChairsReclinersChoice == 2) {
                                            System.out.println("Choose recliner material:");
                                            readMenuFromFile("MENU_RECLINER_MATERIAL.txt");
                                            System.out.print("Enter material choice number or 0 to exit section: ");
                                            int mat = sc.nextInt();
                                            if (mat == 0) {
                                                break;
                                            }
                                           
                                            if (mat < 1 || mat > MENU_RECLINER_MATERIAL.length) {
                                                System.out.println("ERROR");
                                                realisticDelay();
                                                break;
                                            }
                                            int materialIndex = mat - 1; // 0 => Felt, 1 => Leather

                                            System.out.println("Choose recliner colour:");
                                            for (int i = 0; i < RECLINER_COLOURS. length; i++) {
                                                System.out.println((i + 1) + " - " + RECLINER_COLOURS[i][0] + " (" + RECLINER_COLOURS[i][1] + ")");
                                            }

                                            System.out.println("0 - Exit Section");
                                            System.out.print("Enter colour choice number or 0 to exit section: ");
                                            int colorChoice = sc.nextInt();
                                            if (colorChoice == 0) {
                                                break;
                                            }
                                           
                                            if (colorChoice < 1 || colorChoice > RECLINER_COLOURS. length) {
                                                System.out.println("ERROR");
                                                realisticDelay();
                                                break;
                                            }
                                            int colorIndex = colorChoice - 1;
                                            int price = RECLINER_PRICES[materialIndex][colorIndex];

                                            total += price;
                                            addShopItem("Furniture - Recliner", MENU_RECLINER_MATERIAL[materialIndex][1] + " - " + RECLINER_COLOURS[colorIndex][0], price);
                                            System.out.print("Enter 'Y' to stay in Recliners or 'N' to exit to main menu: ");
                                            String reclStay = sc.next();
                                            if (isYes(reclStay)) {
                                                furniturekitchenyn = "Y";
                                            }
                                            else {
                                                furniturekitchenyn = "N";
                                            }
                                            break;
                                        }
                                        else {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                            break;
                                        }
                                    }

                                case 3:
                                    System.out.println("TABLES/BEDS");
                                    System.out.println("To buy, please visit a store nearest to you!");
                                    realisticDelay();
                                    break;

                                case 4: {
                                        System.out.println("KITCHEN");
                                        System.out.println("Please choose a kitchen category:");
                                        System.out.println("1 - Appliances");
                                        System.out.println("2 - Slabs/Cupboards");
                                        System.out.println("3 - Utensils");
                                        System.out.println("0 - Exit Section");
                                        int FurnitureKitchenChoice = sc.nextInt();

                                        if (FurnitureKitchenChoice == 0) {
                                            break;
                                        }

                                        realisticDelay();

                                        switch (FurnitureKitchenChoice) {
                                            case 1: {
                                                    readMenuFromFile("MENU_KITCHEN_APPLIANCES.txt");
                                                    System.out.print("Enter choice number or 0 to exit section: ");
                                                    int choice = sc.nextInt();

                                                    if (choice == 0) {
                                                        break;
                                                    }

                                                    int price = getPriceFromMenu(MENU_KITCHEN_APPLIANCES, choice);
                                                    if (price == -1) {
                                                        System.out.println("ERROR");
                                                        realisticDelay();
                                                        break;
                                                    }

                                                    System.out.print("Enter quantity: ");
                                                    int qty = sc.nextInt();
                                                    int lineAmt = qty * price;
                                                    total += lineAmt;
                                                    addShopItem("Kitchen - Appliances", MENU_KITCHEN_APPLIANCES[choice - 1][1] + " x" + qty, lineAmt);
                                                    System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                    furniturekitchenyn = sc.next();
                                                    break;
                                                }

                                            case 2:
                                                System.out.println("For Slabs and other hardware, please visit the shop nearest to you!");
                                                realisticDelay();
                                                break;

                                            case 3: {
                                                    System.out.println("Please choose a type of utensil:");
                                                    readMenuFromFile("MENU_KITCHEN_UTENSILS.txt");
                                                    System.out.print("Enter choice number or 0 to exit section: ");
                                                    int choice = sc.nextInt();

                                                    if (choice == 0) {
                                                        break;
                                                    }

                                                    int price = getPriceFromMenu(MENU_KITCHEN_UTENSILS, choice);
                                                    if (price == -1) {
                                                        System.out.println("ERROR");
                                                        realisticDelay();
                                                        break;
                                                    }

                                                    System.out.print("Enter quantity: ");
                                                    int qty = sc.nextInt();
                                                    int lineAmt = qty * price;
                                                    total += lineAmt;
                                                    addShopItem("Kitchen - Utensils", MENU_KITCHEN_UTENSILS[choice - 1][1] + " x" + qty, lineAmt);
                                                    System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                    furniturekitchenyn = sc.next();
                                                    break;
                                                }

                                            default:
                                                System.out.println("ERROR");
                                                realisticDelay();
                                        }
                                        break;
                                    }

                                case 0:
                                    furniturekitchenyn = "N";
                                    break;

                                default:
                                    System.out.println("ERROR");
                                    realisticDelay();
                            }
                        }
                        break;
                    }

                    // clothing
                case 3: {
                        System.out.println("Welcome customer!");
                        System.out.println("For clothing, please visit the nearest BRANDED clothing store and redeem code:");
                        System.out.println("WLkz54LbFGfFMT");
                        System.out.println("for flat 30% off");
                        System.out.println();
                        System.out.println("Enter 1 to exit");
                        int ClothingChoice = sc.nextInt();

                        if (ClothingChoice == 1) {
                            System.out.println("Thank you!");
                        }
                        else {
                            System.out.println("ERROR");
                            realisticDelay();
                        }
                        break;
                    }

                    // restaurant
                case 4: {
                        OpenRestaurant = true; // mark restaurant visited; bill printed only if checkoutRequested
                        Scanner in = sc;
                        String str;
                        String choice;
                        String choice1 = "Y";
                        int dAmt;

                        while (isYes(choice1)) {
                            System.out.println();
                            System.out.println("Enter Your Choice:");
                            System.out.println("!!!Welcome to the Multi Cuisine Restaurant!!!");
                            System.out.println("1: Starters");
                            System.out.println("2: Main Course");
                            System.out.println("3: Dessert Corner");
                            System.out.println("0: Exit Section");
                            int ch = in.nextInt();

                            realisticDelay();

                            if (ch == 0) {
                                break;
                            }

                            switch (ch) {
                                case 1: {
                                        System.out.println("Welcome to Starter Menu!!!");
                                        System.out.println("Enter 'VS' for Veg Starter and 'NVS' for Non-Veg Starter");
                                        str = in.next();
                                        if (str.equalsIgnoreCase("VS")) {
                                            System.out.println();
                                            System.out.println("VEG STARTERS");
                                            readMenuFromFile("MENU_VEG_STARTERS. txt");
                                            choice = "Y";
                                            while (isYes(choice)) {
                                                System.out.print("Choose the veg starter by entering the number or 0 to exit section: ");
                                                int vstr = in.nextInt();

                                                if (vstr == 0) {
                                                    choice = "N";
                                                    continue;
                                                }

                                                System.out.print("Enter the quantity: ");
                                                int tvstr = in.nextInt();
                                                int price = getPriceFromMenu(MENU_VEG_STARTERS, vstr);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                int amt = tvstr * price;
                                                vegstarters[vegCount++] = MENU_VEG_STARTERS[vstr - 1][1] + "\t\t" + amt;
                                                tamt += amt;
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                choice = in.next();
                                            }
                                        }
                                        else if (str.equalsIgnoreCase("NVS")) {
                                            System.out.println();
                                            System.out.println("NON-VEG STARTERS");
                                            readMenuFromFile("MENU_NONVEG_STARTERS. txt");
                                            choice = "Y";
                                            while (isYes(choice)) {
                                                System.out.print("Choose the non-veg starter by entering the number or 0 to exit section: ");
                                                int nvstr = in.nextInt();

                                                if (nvstr == 0) {
                                                    choice = "N";
                                                    continue;
                                                }

                                                System.out.print("Enter the quantity: ");
                                                int tnvstr = in.nextInt();
                                                int price = getPriceFromMenu(MENU_NONVEG_STARTERS, nvstr);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                int amt = tnvstr * price;
                                                nonvegstarters[nonvegCount++] = MENU_NONVEG_STARTERS[nvstr - 1][1] + "\t\t" + amt;
                                                tamt += amt;
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                choice = in.next();
                                            }
                                        }
                                        else {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                        }
                                        break;
                                    }

                                case 2: {
                                        System.out.println();
                                        System.out.println("Main Course: Indian and Chinese Dishes!");
                                        System.out.println("Enter 'V' for Indian Veg Dishes, 'NV' for Indian Non-Veg Dishes and 'C' for Chinese Dishes");
                                        str = in.next();
                                        if (str.equalsIgnoreCase("V")) {
                                            System.out.println();
                                            System.out.println("VEG MUGHLAI");
                                            readMenuFromFile("MENU_VEG_MAINS.txt");
                                            System.out.println("13. Roti Choices (submenu)");
                                            choice = "Y";
                                            while (isYes(choice)) {
                                                System.out.print("Choose the order by entering the number or 0 to exit section: ");
                                                int vfd = in.nextInt();

                                                if (vfd == 0) {
                                                    choice = "N";
                                                    continue;
                                                }

                                                System.out.print("Enter the quantity: ");
                                                int tvfd = in.nextInt();

                                                int amt = 0;
                                                if (vfd >= 1 && vfd <= 12) {
                                                    int price = getPriceFromMenu(MENU_VEG_MAINS, vfd);
                                                    if (price == -1) {
                                                        System.out.println("ERROR");
                                                        realisticDelay();
                                                    }
                                                    else {
                                                        amt = tvfd * price;
                                                    }
                                                }
                                                else if (vfd == 13) {
                                                    System.out.println("Choose Roti Type (or 0 to exit):");
                                                    readMenuFromFile("MENU_ROTI.txt");
                                                    int rChoice = in.nextInt();

                                                    if (rChoice == 0) {
                                                        amt = 0;
                                                    }
                                                    else {
                                                        int price = getPriceFromMenu(MENU_ROTI, rChoice);
                                                        if (price == -1) {
                                                            System.out.println("Invalid roti choice, skipping.");
                                                            amt = 0;
                                                        }
                                                        else {
                                                            amt = tvfd * price;
                                                        }
                                                    }
                                                }
                                                else {
                                                    System.out.println("Invalid choice.");
                                                    amt = 0;
                                                }

                                                tamt1 += amt;
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                choice = in.next();
                                            }
                                        }
                                        else if (str.equalsIgnoreCase("NV")) {
                                            System.out.println();
                                            System.out.println("NON-VEG MUGHLAI");
                                            readMenuFromFile("MENU_NONVEG_MAINS.txt");
                                            choice = "Y";
                                            while (isYes(choice)) {
                                                System.out.print("Choose the order by entering the number or 0 to exit section: ");
                                                int vfd = in.nextInt();

                                                if (vfd == 0) {
                                                    choice = "N";
                                                    continue;
                                                }

                                                System.out.print("Enter the quantity: ");
                                                int tvfd = in.nextInt();
                                                int price = getPriceFromMenu(MENU_NONVEG_MAINS, vfd);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }

                                                int amt = tvfd * price;
                                                tamt1 += amt;
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                choice = in.next();
                                            }
                                        }
                                        else if (str.equalsIgnoreCase("C")) {
                                            System.out.println();
                                            System.out.println("CHINESE BOWLS");
                                            readMenuFromFile("MENU_CHINESE.txt");
                                            choice = "Y";
                                            while (isYes(choice)) {
                                                System.out.print("Choose the order by entering the number or 0 to exit section: ");
                                                int fd = in.nextInt();

                                                if (fd == 0) {
                                                    choice = "N";
                                                    continue;
                                                }

                                                System.out.print("Enter the quantity: ");
                                                int tfd = in.nextInt();
                                                int price = getPriceFromMenu(MENU_CHINESE, fd);
                                                if (price == -1) {
                                                    System.out.println("ERROR");
                                                    realisticDelay();
                                                    continue;
                                                }
                                                else {
                                                    int amt = tfd * price;
                                                    chinesemains[chineCount++] = MENU_CHINESE[fd - 1][1] + "\t\t" + amt;
                                                    tamt1 += amt;
                                                }
                                                System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                                choice = in.next();
                                            }
                                        }
                                        else {
                                            System.out.println("ERROR");
                                            realisticDelay();
                                        }
                                        break;
                                    }

                                case 3: {
                                        System.out.println();
                                        System.out.println("DESSERT CORNER");
                                        readMenuFromFile("MENU_DESSERTS.txt");
                                        choice = "Y";
                                        while (isYes(choice)) {
                                            System.out.print("Choose the dessert by entering the number or 0 to exit section: ");
                                            int d = in.nextInt();

                                            if (d == 0) {
                                                choice = "N";
                                                continue;
                                            }

                                            System.out.print("Enter the quantity: ");
                                            int totald = in.nextInt();
                                            int price = getPriceFromMenu(MENU_DESSERTS, d);
                                            if (price == -1) {
                                                System.out.println("ERROR");
                                                realisticDelay();
                                                continue;
                                            }
                                            else {
                                                dAmt = totald * price;
                                                desserts[dessertCount++] = MENU_DESSERTS[d - 1][1] + "\t\t" + dAmt;
                                                tamt2 += dAmt;
                                            }
                                            System.out.print("Enter 'Y' to stay in section or 'N' to exit section: ");
                                            choice = in.next();
                                        }
                                        break;
                                    }

                                default:
                                    System.out.println("ERROR");
                                    realisticDelay();
                            }

                            System.out.print("Enter 'Y' to stay in restaurant or 'N' to exit the restaurant: ");
                            choice1 = in.next();
                        }
                        break;
                    }
                case 5: {
                        if (isAdmin) {
                            adminMenu();
                        }
                        else {
                            System.out.println("Invalid choice. Try again.");
                        }
                        break;
                    }

                default:
                    System.out.println("Invalid main menu choice. Try again.");
                    realisticDelay();
            }
        }

        // Only print bills if user explicitly requested checkout
        if (checkoutRequested) {
            // Create a JFrame for the bill
            showBillInFrame();
        }
    }

    // Display opening screen
    void displayOpeningScreen() {
        System.out.println("\n\n=====================================");
        System.out.println("         " + projectName);
        System.out.println("=====================================");
        System.out.println("Programmed by: " + programmer);
        System.out.println("Class: " + className);
        System.out.println("Roll No: " + rollNo);
        System.out.println("=====================================");
        System.out.println("Press Enter to continue...");
        try {
            sc.nextLine();
        }
        catch (Exception e) {
        }
    }

    // Check for admin access
    void checkAdminAccess() {
        System.out.println("\n");
        System.out.println("Are you an admin? (Y/N)");
        String adminChoice = sc.next();

        if (isYes(adminChoice)) {
            System.out.println("Enter admin code:");
            String code = sc.next();

            if (code.equals(adminCode)) {
                isAdmin = true;
                System.out.println("Admin access granted!");

                realisticDelay();
            }
            else {
                System.out.println("Invalid admin code. Continuing as regular user...");

                realisticDelay();
            }
        }
    }

    // Admin menu
    void adminMenu() {
        while (true) {
            System.out.println("\n\n");
            System.out.println("ADMIN MENU");
            System.out.println("1: Edit Menu Items");
            System.out.println("2: Delete Menu Items");
            System.out.println("0: Exit Admin Menu");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 0) {
                break;
            }

            switch (choice) {
                case 1:
                    editMenuItems();
                    break;
                case 2:
                    deleteMenuItems();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Edit menu items
    void editMenuItems() {
        System.out.println("\n");
        System.out.println("SELECT MENU TO EDIT:");
        System.out.println("1: Frozen Meats");
        System.out.println("2: Frozen Dairy");
        System.out.println("3: Grains - Pulses");
        System.out.println("4: Grains - Rice");
        System.out.println("5: Grains - Others");
        System.out.println("6: Sauces - Main");
        System.out.println("7: Sauces - Others");
        System.out.println("8: Powders/Mixes");
        System.out.println("9: Miscellaneous - Main");
        System.out.println("10: Miscellaneous - Drinks");
        System.out.println("11: Sofas");
        System.out.println("12: Kitchen - Appliances");
        System.out.println("13: Kitchen - Utensils");
        System.out.println("14: Veg Starters");
        System.out.println("15: Non-Veg Starters");
        System.out.println("16: Veg Mains");
        System.out.println("17: Roti");
        System.out.println("18: Non-Veg Mains");
        System.out.println("19: Chinese");
        System.out.println("20: Desserts");
        System.out.println("0: Exit");
        System.out.print("Enter choice: ");
        int menuChoice = sc.nextInt();

        if (menuChoice == 0) {
            return;
        }

        String[][] menuToEdit = null;
        String menuName = "";
        String fileName = "";

        switch (menuChoice) {
            case 1:
                menuToEdit = MENU_FROZEN_MEATS;
                menuName = "Frozen Meats";
                fileName = "MENU_FROZEN_MEATS.txt";
                break;
            case 2:
                menuToEdit = MENU_FROZEN_DAIRY;
                menuName = "Frozen Dairy";
                fileName = "MENU_FROZEN_DAIRY.txt";
                break;
            case 3:
                menuToEdit = MENU_GRAINS_PULSES;
                menuName = "Grains - Pulses";
                fileName = "MENU_GRAINS_PULSES.txt";
                break;
            case 4:
                menuToEdit = MENU_GRAINS_RICE;
                menuName = "Grains - Rice";
                fileName = "MENU_GRAINS_RICE.txt";
                break;
            case 5:
                menuToEdit = MENU_GRAINS_OTHERS;
                menuName = "Grains - Others";
                fileName = "MENU_GRAINS_OTHERS. txt";
                break;
            case 6:
                menuToEdit = MENU_SAUCES_MAIN;
                menuName = "Sauces - Main";
                fileName = "MENU_SAUCES_MAIN.txt";
                break;
            case 7:
                menuToEdit = MENU_SAUCES_OTHERS;
                menuName = "Sauces - Others";
                fileName = "MENU_SAUCES_OTHERS. txt";
                break;
            case 8:
                menuToEdit = MENU_POWDERS;
                menuName = "Powders/Mixes";
                fileName = "MENU_POWDERs. txt";
                break;
            case 9:
                menuToEdit = MENU_MISC_MAIN;
                menuName = "Miscellaneous - Main";
                fileName = "MENU_MISC_MAIN.txt";
                break;
            case 10:
                menuToEdit = MENU_MISC_DRINKS;
                menuName = "Miscellaneous - Drinks";
                fileName = "MENU_MISC_DRINKS.txt";
                break;
            case 11:
                menuToEdit = MENU_SOFAS;
                menuName = "Sofas";
                fileName = "MENU_SOFAS.txt";
                break;
            case 12:
                menuToEdit = MENU_KITCHEN_APPLIANCES;
                menuName = "Kitchen - Appliances";
                fileName = "MENU_KITCHEN_APPLIANCES.txt";
                break;
            case 13:
                menuToEdit = MENU_KITCHEN_UTENSILS;
                menuName = "Kitchen - Utensils";
                fileName = "MENU_KITCHEN_UTENSILS.txt";
                break;
            case 14:
                menuToEdit = MENU_VEG_STARTERS;
                menuName = "Veg Starters";
                fileName = "MENU_VEG_STARTERS. txt";
                break;
            case 15:
                menuToEdit = MENU_NONVEG_STARTERS;
                menuName = "Non-Veg Starters";
                fileName = "MENU_NONVEG_STARTERS. txt";
                break;
            case 16:
                menuToEdit = MENU_VEG_MAINS;
                menuName = "Veg Mains";
                fileName = "MENU_VEG_MAINS.txt";
                break;
            case 17:
                menuToEdit = MENU_ROTI;
                menuName = "Roti";
                fileName = "MENU_ROTI.txt";
                break;
            case 18:
                menuToEdit = MENU_NONVEG_MAINS;
                menuName = "Non-Veg Mains";
                fileName = "MENU_NONVEG_MAINS.txt";
                break;
            case 19:
                menuToEdit = MENU_CHINESE;
                menuName = "Chinese";
                fileName = "MENU_CHINESE.txt";
                break;
            case 20:
                menuToEdit = MENU_DESSERTS;
                menuName = "Desserts";
                fileName = "MENU_DESSERTS.txt";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("\n\n");
        System.out.println("EDITING " + menuName + " MENU:");
        for (int i = 0; i < menuToEdit.length; i++) {
            if (menuToEdit[i] != null) {
                System.out.println((i+1) + ": " + menuToEdit[i][1] + " - Rs.  " + menuToEdit[i][2]);
            }
        }
        System.out.println("0: Exit");
        System.out.print("Enter item number to edit: ");
        int itemChoice = sc.nextInt();

        if (itemChoice == 0) {
            return;
        }

        if (itemChoice < 1 || itemChoice > menuToEdit.length || menuToEdit[itemChoice-1] == null) {
            System.out.println("Invalid item number.");
            return;
        }

        System.out.println("Current item: " + menuToEdit[itemChoice-1][1] + " - Rs.  " + menuToEdit[itemChoice-1][2]);
        sc.nextLine();
        System.out.print("Enter new item name (or press Enter to keep current): ");
        String newName = sc.nextLine();
        if (!newName.isEmpty()) {
            menuToEdit[itemChoice-1][1] = newName;
        }

        System.out.print("Enter new price (or press Enter to keep current): ");
        String newPriceStr = sc.nextLine();
        if (!newPriceStr.isEmpty()) {
            try {
                int newPrice = Integer.parseInt(newPriceStr);
                menuToEdit[itemChoice-1][2] = String.valueOf(newPrice);
            }
            catch (Exception e) {
                System.out.println("Invalid price. Keeping current price.");
            }
        }

        // Update the menu file
        writeMenuToFile(fileName, menuToEdit);
        System.out.println("Menu item updated successfully!");
    }

    // Delete menu items
    void deleteMenuItems() {
        System.out.println("\n\n");
        System.out.println("SELECT MENU TO DELETE FROM:");
        System.out.println("1: Frozen Meats");
        System.out.println("2: Frozen Dairy");
        System.out.println("3: Grains - Pulses");
        System.out.println("4: Grains - Rice");
        System.out.println("5: Grains - Others");
        System.out.println("6: Sauces - Main");
        System.out.println("7: Sauces - Others");
        System.out.println("8: Powders/Mixes");
        System.out.println("9: Miscellaneous - Main");
        System.out.println("10: Miscellaneous - Drinks");
        System.out.println("11: Sofas");
        System.out.println("12: Kitchen - Appliances");
        System.out.println("13: Kitchen - Utensils");
        System.out.println("14: Veg Starters");
        System.out.println("15: Non-Veg Starters");
        System.out.println("16: Veg Mains");
        System.out.println("17: Roti");
        System.out.println("18: Non-Veg Mains");
        System.out.println("19: Chinese");
        System.out.println("20: Desserts");
        System.out.println("0: Exit");
        System.out.print("Enter choice: ");
        int menuChoice = sc.nextInt();

        if (menuChoice == 0) {
            return;
        }

        String[][] menuToDeleteFrom = null;
        String menuName = "";
        String fileName = "";

        switch (menuChoice) {
            case 1:
                menuToDeleteFrom = MENU_FROZEN_MEATS;
                menuName = "Frozen Meats";
                fileName = "MENU_FROZEN_MEATS.txt";
                break;
            case 2:
                menuToDeleteFrom = MENU_FROZEN_DAIRY;
                menuName = "Frozen Dairy";
                fileName = "MENU_FROZEN_DAIRY.txt";
                break;
            case 3:
                menuToDeleteFrom = MENU_GRAINS_PULSES;
                menuName = "Grains - Pulses";
                fileName = "MENU_GRAINS_PULSES.txt";
                break;
            case 4:
                menuToDeleteFrom = MENU_GRAINS_RICE;
                menuName = "Grains - Rice";
                fileName = "MENU_GRAINS_RICE.txt";
                break;
            case 5:
                menuToDeleteFrom = MENU_GRAINS_OTHERS;
                menuName = "Grains - Others";
                fileName = "MENU_GRAINS_OTHERS. txt";
                break;
            case 6:
                menuToDeleteFrom = MENU_SAUCES_MAIN;
                menuName = "Sauces - Main";
                fileName = "MENU_SAUCES_MAIN.txt";
                break;
            case 7:
                menuToDeleteFrom = MENU_SAUCES_OTHERS;
                menuName = "Sauces - Others";
                fileName = "MENU_SAUCES_OTHERS. txt";
                break;
            case 8:
                menuToDeleteFrom = MENU_POWDERS;
                menuName = "Powders/Mixes";
                fileName = "MENU_POWDERs. txt";
                break;
            case 9:
                menuToDeleteFrom = MENU_MISC_MAIN;
                menuName = "Miscellaneous - Main";
                fileName = "MENU_MISC_MAIN.txt";
                break;
            case 10:
                menuToDeleteFrom = MENU_MISC_DRINKS;
                menuName = "Miscellaneous - Drinks";
                fileName = "MENU_MISC_DRINKS.txt";
                break;
            case 11:
                menuToDeleteFrom = MENU_SOFAS;
                menuName = "Sofas";
                fileName = "MENU_SOFAS.txt";
                break;
            case 12:
                menuToDeleteFrom = MENU_KITCHEN_APPLIANCES;
                menuName = "Kitchen - Appliances";
                fileName = "MENU_KITCHEN_APPLIANCES.txt";
                break;
            case 13:
                menuToDeleteFrom = MENU_KITCHEN_UTENSILS;
                menuName = "Kitchen - Utensils";
                fileName = "MENU_KITCHEN_UTENSILS.txt";
                break;
            case 14:
                menuToDeleteFrom = MENU_VEG_STARTERS;
                menuName = "Veg Starters";
                fileName = "MENU_VEG_STARTERS. txt";
                break;
            case 15:
                menuToDeleteFrom = MENU_NONVEG_STARTERS;
                menuName = "Non-Veg Starters";
                fileName = "MENU_NONVEG_STARTERS. txt";
                break;
            case 16:
                menuToDeleteFrom = MENU_VEG_MAINS;
                menuName = "Veg Mains";
                fileName = "MENU_VEG_MAINS.txt";
                break;
            case 17:
                menuToDeleteFrom = MENU_ROTI;
                menuName = "Roti";
                fileName = "MENU_ROTI.txt";
                break;
            case 18:
                menuToDeleteFrom = MENU_NONVEG_MAINS;
                menuName = "Non-Veg Mains";
                fileName = "MENU_NONVEG_MAINS.txt";
                break;
            case 19:
                menuToDeleteFrom = MENU_CHINESE;
                menuName = "Chinese";
                fileName = "MENU_CHINESE.txt";
                break;
            case 20:
                menuToDeleteFrom = MENU_DESSERTS;
                menuName = "Desserts";
                fileName = "MENU_DESSERTS.txt";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        System.out.println("\n\n");
        System.out.println("DELETING FROM " + menuName + " MENU:");
        for (int i = 0; i < menuToDeleteFrom.length; i++) {
            if (menuToDeleteFrom[i] != null) {
                System.out.println((i+1) + ": " + menuToDeleteFrom[i][1] + " - Rs.  " + menuToDeleteFrom[i][2]);
            }
        }
        System.out.println("0: Exit");
        System.out.print("Enter item number to delete: ");
        int itemChoice = sc.nextInt();

        if (itemChoice == 0) {
            return;
        }

        if (itemChoice < 1 || itemChoice > menuToDeleteFrom.length || menuToDeleteFrom[itemChoice-1] == null) {
            System.out.println("Invalid item number.");
            return;
        }

        System.out.println("Are you sure you want to delete: " + menuToDeleteFrom[itemChoice-1][1] + " - Rs.  " + menuToDeleteFrom[itemChoice-1][2] + "? (Y/N)");
        String confirm = sc.next();

        if (isYes(confirm)) {
            // Mark the item as deleted by setting it to null
            menuToDeleteFrom[itemChoice-1] = null;

            // Update the menu file
            writeMenuToFile(fileName, menuToDeleteFrom);
            System.out.println("Menu item deleted successfully!");
        }
        else {
            System.out.println("Deletion cancelled.");
        }
    }

    // Show bill in JFrame
    // Show bill in JFrame
    void showBillInFrame() {
        // Create a new frame
        JFrame billFrame = new JFrame("TechnoFarm Bill");
        billFrame.setSize(600, 800);
        billFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        billFrame.setLocationRelativeTo(null); // Center the window

        // Create a panel to hold the bill content
        JPanel billPanel = new JPanel();
        billPanel.setLayout(new BorderLayout());

        // Create a text area to display the bill
        JTextArea billTextArea = new JTextArea();
        billTextArea.setEditable(false);
        billTextArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        // Build the bill content
        StringBuilder billContent = new StringBuilder();

        // Shop bill
        if (OpenShop) {
            billContent.append("==================================\n");
            billContent.append("TECHNOFARM SUPERMARKET BILL \n");
            billContent.append("*************************************\n");
            billContent.append("Bill no: " + (Math.round(1000*(Math.random())))+"\n");
            billContent.append("*************************************\n");

            if (shopCount == 0) {
                billContent.append("No shop items purchased.\n");
            }
            else {
                String currentSection = "";
                for (int i = 0; i < shopCount; i++) {
                    String sec = shopSections[i];
                    String itemLine = shopItems[i];
                    if (!sec.equals(currentSection)) {
                        if (!currentSection.equals("")) {
                            billContent.append("\n");
                        }
                        billContent.append(sec + ":\n");
                        currentSection = sec;
                    }
                    billContent.append(itemLine + "\n");
                }
            }

            billContent.append("************************************\n");
            billContent.append("Amount = Rs. " + (int) total + "\n");
            double gsti = Math.round(18.0 / 100 * total);
            billContent.append("GST (18%) = Rs. " + (int) gsti + "\n");
            double itotal = Math.round(total + gsti);
            billContent.append("Total Amount Payable = Rs. " + (int) itotal + "\n");
            billContent.append("************************************\n");
            billContent.append("Thanks for swinging by!\n");
            billContent.append("You bring the cart, we fill the heart.\n");
            billContent.append("See you soon! \n");
            billContent.append("===================================\n");
        }

        // Restaurant bill
        if (OpenRestaurant) {

            if (OpenShop) {
                billContent.append("\n\n");
            }

            billContent.append("==================================\n");
            billContent.append("MULTI CUISINE RESTAURANT BILL\n");
            billContent.append("*************************************\n");

            if (tamt == 0 && tamt1 == 0 && tamt2 == 0) {
                billContent.append("No restaurant items purchased.\n");
            }
            else {
                if (tamt > 0) {
                    billContent.append("Starters:\n");
                    if (vegCount > 0) {
                        billContent.append("Veg Starters:\n");
                        for (int i = 0; i < vegCount; i++) {
                            billContent.append(vegstarters[i] + "\n");
                        }
                    }
                   
                    if (nonvegCount > 0) {
                        billContent.append("Non-Veg Starters:\n");
                        for (int i = 0; i < nonvegCount; i++) {
                            billContent.append(nonvegstarters[i] + "\n");
                        }
                    }
                    billContent.append("\n");
                }

                if (tamt1 > 0) {
                    billContent.append("Main Course:\n");
                    if (chineCount > 0) {
                        billContent.append("Chinese Dishes:\n");
                        for (int i = 0; i < chineCount; i++) {
                            billContent.append(chinesemains[i] + "\n");
                        }
                    }
                    billContent.append("Indian Dishes total = Rs.  " + tamt1 + "\n\n");
                }

                if (tamt2 > 0) {
                    billContent.append("Desserts:\n");
                    for (int i = 0; i < dessertCount; i++) {
                        billContent.append(desserts[i] + "\n");
                    }
                    billContent.append("\n");
                }
            }

            billContent.append("************************************\n");
            double tot = tamt + tamt1 + tamt2;
            billContent.append("Amount = Rs.  " + (int) tot + "\n");
            double gstRest = Math.round(tot * 12.0 / 100.0);
            billContent.append("GST (12%) = Rs.  " + (int) gstRest + "\n");
            double totalPay = tot + gstRest;
            billContent.append("Total Amount Payable = Rs.  " + (int) totalPay + "\n");
            billContent.append("************************************\n");
            billContent.append("Well, don't you have great taste! \n");
            billContent.append("Thanks for dining with us.\n");
            billContent.append("We look forward to seeing you again!\n");
            billContent.append("===================================\n");
        }

        if (!OpenShop && !OpenRestaurant) {
            billContent.append("Nothing you like?\n");
            billContent.append("Thank you for browsing.\n");
            billContent.append("Come back soon!\n");
        }

        // Set the text area content
        billTextArea.setText(billContent.toString());

        // Add the text area to a scroll pane
        JScrollPane scrollPane = new JScrollPane(billTextArea);
        billPanel.add(scrollPane, BorderLayout.CENTER);

        // Create a print button
        JButton printButton = new JButton("Print Bill");
        printButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // Create a non-modal dialog to show "Printing..."
                    // The 'false' allows code execution to continue.
                    JDialog printingDialog = new JDialog(billFrame, "Printing...", false);
                    printingDialog.setSize(300, 100);
                    printingDialog.setLocationRelativeTo(billFrame);

                    JPanel dialogPanel = new JPanel(new BorderLayout());
                    JLabel messageLabel = new JLabel("Printing...", JLabel.CENTER);
                    dialogPanel.add(messageLabel, BorderLayout.CENTER);

                    printingDialog.add(dialogPanel);
                    printingDialog.setVisible(true);
                    realisticDelay();
                    // Write the bill to a file immediately after showing the dialog
                    writeBillToFile("BILL.txt", billContent.toString());

                    // Close the "Printing..." dialog now that the task is done
                    printingDialog.setVisible(false);
                    printingDialog.dispose();

                    // Show a confirmation message to the user
                    JOptionPane.showMessageDialog(billFrame, "Bill successfully saved to BILL.txt", "Print Complete!", JOptionPane.INFORMATION_MESSAGE);
                }
            });

        // Add the print button to a panel at the bottom
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(printButton);
        billPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add the panel to the frame
        billFrame.add(billPanel);

        // Make the frame visible
        billFrame.setVisible(true);
    }

    // main entry
    public static void main(String[] args) {
        new TechnoFarm().run();
    }

    // get price
    int getPriceFromMenu(String[][] menu, int choice) {
        if (choice < 1 || choice > menu.length) {
            return -1;
        }
       
        if (menu[choice - 1] == null || menu[choice - 1].length < 3 || menu[choice - 1][2] == null) {
            return -1;
        }
       
        try {
            return Integer.parseInt(menu[choice - 1][2]);
        }
        catch (Exception e) {
            return -1;
        }
    }
}