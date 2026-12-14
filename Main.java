import java.util.*;
import java.io.*;

public class Main {
    public static Scanner sc = new Scanner(System.in);

    static ArrayList<String[]> dataList = new ArrayList<>();
    static ArrayList<String[]> accounts = new ArrayList<>();
    static ArrayList<String> categories = new ArrayList<>();
    static String verifyString = "";

    static int usedLastId = 10;
    static String showSortField = "id";
    static String showSortOrder = "asc";
    static boolean showName = true;
    static boolean showBrand = true;
    static boolean showCatalog = true;
    static boolean showCount = true;
    static boolean showWeight = true;
    static boolean showPrice = true;
    static int showDefaultPerpage = 5;

    public static void main(String[] args) {
        loadAccounts();

        loadData();
        loadCategories();
        loadConfig();

        loginProcess();

        showMain();

        while (true) {

            readCommands();

        } // while
    }// static main

    /*
     * [ID]:4
     * [Name]:12
     * [Brand]:12
     * [Catalog]:12
     * [Count]:7
     * [Weight]:8 (4)?
     * [Price]:7
     */
    public static void goBack() {
        System.out.println("[0].Go_back_to_main_menu [99].Exit_system");
    }

    public static void showMain() {
        System.out.print("****************************************\n" +
                "1.Show_a 2.Show_p 3.Show_by_c 4.Search 5.Mod 6.Del 7.Add_storage\n" +
                "8.Add_cat 9.Show_cat 10.Set_field 11.Set_page 12.Set_order 13.Set_sort\n" +
                "14.Show_r 15.Opt 16.Show_acc 17.Add_acc 18.Del_acc 19.Mod_acc 20.Logout 99.Exit\n" +
                "****************************************\n");
    }

    public static void loginProcess() {
        int loginFail = 0;
        while (loginFail < 3) {
            if (login()) {
                break;
            } // if
            loginFail++;
            if (loginFail == 3) {
                System.exit(0);
            } // if
        } // while
    }

    public static void Function_1() {

        ArrayList<String[]> sortedList = getSortedList();
        printTable(sortedList);
        goBack();

    }

    public static void Function_2() {

    }

    public static void Function_3() {
        Collections.sort(dataList, (a, b) -> a[0].compareTo(b[0]));
        System.out.println("Catalogs:\n" +
                "[1].Food [2].Drink [3].Book");
        goBack();

        String inputCatalog = sc.nextLine();
        String find = null;
        while (true) {
            if (Integer.parseInt(inputCatalog) >= 0 && Integer.parseInt(inputCatalog) < 4
                    || Integer.parseInt(inputCatalog) == 99) {
                break;
            } else {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                inputCatalog = sc.nextLine();
            }

        }
        switch (Integer.parseInt(inputCatalog)) {
            case 0: {
                showMain();
                return;

            }
            case 1: {
                find = "Food";
                break;
            }
            case 2: {
                find = "Drink";
                break;
            }
            case 3: {
                find = "Book";
                break;
            }
            case 99: {
                System.exit(0);
            }
        }
        String[] line;
        boolean FOUND = false;
        int foundcount = 0;
        for (int i = 0; i < dataList.size(); i++) {

            line = dataList.get(i);
            if (line[3].equals(find)) {
                FOUND = true;
                foundcount++;
            }
            if (FOUND && foundcount == 1) {
                System.out.println("Input_catalog_to_show:");
                System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]", "[Brand]", "[Catalog]",
                        "[Count]", "[Weight]", "[Price]");
            }
            if (line[3].equals(find)) {
                System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", line[0], line[1], line[2], line[3],
                        line[4], line[5], line[6]);
            }

        }
        goBack();
        String cmd = sc.nextLine();
        switch (cmd) {
            case "0": {
                showMain();
                return;
            }

            case "99":
                System.exit(0);
        }

    }

    public static void Function_4() {
        System.out.println("Search by:");
        System.out.println("[1].ID [2].Name [3].Brand");
        goBack();
        while (true) {
            String searchType = sc.nextLine();

            switch (searchType) {
                case "0": {
                    showMain();
                    break;
                }
                case "1": {
                    int i;
                    System.out.println("Input_target:");
                    String inputID;
                    while (true) {
                        inputID = sc.nextLine();
                        inputID = String.format("%04d", Integer.parseInt(inputID));
                        inputID = inputID.trim();
                        if (inputID.length() > 4 || !(inputID.matches("\\d{4}"))) {
                            System.out.println("Error_wrong_data");
                            System.out.println("Please_input_again:");
                        } else
                            break;
                    }
                    int printcount = 0;
                    for (i = 0; i < dataList.size(); i++) {
                        String[] line = dataList.get(i);
                        if (line[0].equals(inputID)) {
                            printcount++;
                            if (printcount == 1) {
                                System.out.println("Search_result:");
                                System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]",
                                        "[Brand]",
                                        "[Catalog]", "[Count]", "[Weight]", "[Price]");
                            }
                            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", line[0], line[1], line[2],
                                    line[3], line[4], line[5], line[6]);

                        }

                    }
                    if (printcount == 0)
                        System.out.println("Error_no_result");
                    break;
                }
                case "2": {
                    System.out.println("Input_target:");
                    int i;
                    String inputName;
                    while (true) {
                        inputName = sc.nextLine();

                        if (inputName.length() > 12 || inputName.matches("\\d+")) {
                            System.out.println("Error_wrong_data\n" + "Please_input_again:");

                        } else
                            break;
                    }
                    int printcount = 0;
                    for (i = 0; i < dataList.size(); i++) {
                        String[] line = dataList.get(i);
                        if (line[1].equals(inputName)) {
                            printcount++;
                            if (printcount == 1) {
                                System.out.println("Search_result:");
                                System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]",
                                        "[Brand]",
                                        "[Catalog]", "[Count]", "[Weight]", "[Price]");
                            }
                            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", line[0], line[1], line[2],
                                    line[3], line[4], line[5], line[6]);

                        }

                    }
                    if (printcount == 0) {
                        System.out.println("Error_no_result");
                    }

                    break;

                }
                case "3": {
                    String inputBrand;
                    System.out.println("Input_target:");

                    while (true) {
                        inputBrand = sc.nextLine();
                        if (inputBrand.length() > 12 || inputBrand.matches("\\d+")) {
                            System.out.println("Error_wrong_data\n" + "Please_input_again:");
                        } else
                            break;
                    }
                    int i;
                    String[] line;
                    int printcount = 0;
                    for (i = 0; i < dataList.size(); i++) {
                        line = dataList.get(i);
                        if (line[2].equals(inputBrand)) {
                            printcount++;
                            if (printcount == 1) {
                                System.out.println("Search_result:");
                                System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]",
                                        "[Brand]",
                                        "[Catalog]", "[Count]", "[Weight]", "[Price]");
                            }
                            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", line[0], line[1], line[2],
                                    line[3], line[4], line[5], line[6]);

                        }
                    }
                    if (printcount == 0) {
                        System.out.println("Error_no_result");

                    }
                    break;
                }
                case "99":
                    System.exit(0);
                    break;
            }
            if (searchType.equals("0"))
                return;
            System.out.println("[1].Restart_search [0].Go_back_to_main_menu [99].Exit_system");
            searchType = sc.nextLine();
            if (searchType.equals("99"))
                System.exit(0);
            System.out.println("Search by:");
            System.out.println("[1].ID [2].Name [3].Brand");
            goBack();
        }
    }

    public static void Function_5() {
        System.out.println("Input_ID_to_be_modified:");
        String inputID = sc.nextLine();
        inputID = String.format("%04d", Integer.parseInt(inputID));
        int i;
        String[] line = null;
        boolean FOUND = false;
        for (i = 0; i < dataList.size(); i++) {
            line = dataList.get(i);
            if (line[0].equals(inputID)) {
                FOUND = true;
                break;
            }
        }
        if (FOUND) {
            System.out.println("Search_result:");
            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]", "[Brand]", "[Catalog]",
                    "[Count]", "[Weight]", "[Price]");
            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n",
                    line[0], line[1], line[2], line[3], line[4], line[5], line[6]);

            System.out.println("New_name:");
            String newName = sc.nextLine();
            if (!newName.isEmpty())
                line[1] = newName;

            System.out.println("New_brand:");
            String newBrand = sc.nextLine();
            if (!newBrand.isEmpty())
                line[2] = newBrand;

            System.out.println("Catalogs:[1].Food [2].Drink [3].Book\n" +
                    "New_catalog:");
            String newCatalog = sc.nextLine();
            if (!newCatalog.isEmpty()) {
                switch (Integer.parseInt(newCatalog)) {
                    case 1:
                        line[3] = "Food";
                        break;
                    case 2:
                        line[3] = "Drink";
                        break;
                    case 3:
                        line[3] = "Book";
                        break;
                }

            }

            System.out.println("New_count:");
            String newCount = sc.nextLine();
            if (!newCount.isEmpty())
                line[4] = newCount;

            System.out.println("New_weight:");
            String newWeight = sc.nextLine();
            if (!newWeight.isEmpty())
                line[5] = newWeight;

            System.out.println("New_price:");
            String newPrice = sc.nextLine();
            if (!newPrice.isEmpty())
                line[6] = newPrice;

            dataList.remove(i);
            dataList.add(line);

            try {
                BufferedWriter br = new BufferedWriter(new FileWriter("data.txt"));
                for (int j = 0; j < dataList.size(); j++) {
                    String[] pair = dataList.get(j);
                    br.write(String.format("%s %s %s %s %s %s %s",
                            pair[0], pair[1], pair[2], pair[3], pair[4], pair[5], pair[6]));
                    br.newLine();
                }

                br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Modify_data_success");
        }
        goBack();
        String cmd = sc.nextLine();
        switch (cmd) {
            case "0": {
                showMain();
                return;
            }

            case "99":
                System.exit(0);
        }

    }

    public static void Function_6() {
        loadData();
        System.out.println("Input_ID_to_be_deleted:");
        boolean FOUND = false;
        String inputID = sc.nextLine();
        inputID = String.format("%04d", Integer.parseInt(inputID));
        for (int i = 0; i < dataList.size(); i++) {
            String[] line = dataList.get(i);
            if (inputID.equals(line[0])) {
                dataList.remove(i);
                System.out.println("Delete_data_success");
                FOUND = true;
                break;
            }

        }
        if (!FOUND)
            System.out.println("Error_no_such_data");

        try {
            BufferedWriter br = new BufferedWriter(new FileWriter("data.txt"));
            for (int i = 0; i < dataList.size(); i++) {
                String[] line = dataList.get(i);
                br.write(String.format("%s %s %s %s %s %s %s\n", line[0], line[1], line[2], line[3], line[4], line[5],
                        line[6]));

            }
            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        goBack();

        String cmd = sc.nextLine();
        switch (cmd) {
            case "0": {
                showMain();
                return;

            }
            case "99": {
                System.exit(0);
            }
        }
    }

    public static void Function_7() {
        loadCategories();
        System.out.println("Name:");
        String iName = sc.nextLine();
        while (true) {
            if (iName.length() > 12 || iName.matches("\\d+")) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iName = sc.nextLine();
            } else
                break;
        }

        System.out.println("Brand:");
        String iBrand = sc.nextLine();
        while (true) {
            if (iBrand.length() > 12 || iBrand.matches("\\d+")) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iBrand = sc.nextLine();
            } else
                break;
        }

        System.out.print("Catalogs:");

        System.out.println("[1].Food [2].Drink [3].Book");

        System.out.println("Catalog:");
        String iCatalog = sc.nextLine();
        while (true) {
            if (Integer.parseInt(iCatalog) > categories.size()) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iCatalog = sc.nextLine();
            } else
                break;
        }

        System.out.println("Count:");
        String iCount = sc.nextLine();
        while (true) {
            if (iCount.length() > 7 || !iCount.matches("\\d+")) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iCount = sc.nextLine();
            } else
                break;
        }

        System.out.println("Weight:");
        String iWeight = sc.nextLine();
        while (true) {
            if (iWeight.length() > 4 || !iWeight.matches("\\d+")) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iWeight = sc.nextLine();
            } else
                break;
        }

        System.out.println("Price:");
        String iPrice = sc.nextLine();
        while (true) {
            if (iPrice.length() > 7 || !iPrice.matches("\\d+")) {
                System.out.println("Error_wrong_data\n" + "Please_input_again:");
                iPrice = sc.nextLine();
            } else
                break;
        }

        try {
            BufferedWriter br = new BufferedWriter(new FileWriter("data.txt", true));
            br.newLine();
            int currentNum = dataList.size();
            currentNum++;
            String iID = String.format("%04d", currentNum);

            br.write(iID + " " + iName + " " + iBrand + " ");
            int intCatalog = Integer.parseInt(iCatalog);
            String line = "";
            switch (intCatalog) {
                case 1:
                    line = "Food";
                    break;
                case 2:
                    line = "Drink";
                    break;
                case 3:
                    line = "Book";
                    break;
            }
            br.write(line + " " + iCount + " " + iWeight + " " + iPrice);
            System.out.println("Add_contact_success");
            br.close();

        } catch (IOException e) {
            e.printStackTrace();

        }

        goBack();
        String cmd = sc.nextLine();
        switch (cmd) {
            case "0": {
                showMain();
                return;
            }
            case "99": {
                System.exit(0);
            }

        }

    }

    public static void Function_8() {
        System.out.println("Please_input_new_catalog:");
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("catalog.txt", true));
            String inputCategory;
            while (true) {
                inputCategory = sc.nextLine();
                inputCategory = inputCategory.trim();
                inputCategory = Character.toUpperCase(inputCategory.charAt(0)) + inputCategory.substring(1);

                if (inputCategory.length() > 12) {
                    System.out.println("Error_catalog_too_long");
                    System.out.println("Please_input_new_catalog:");
                } else if (categories.contains(inputCategory)) {
                    System.out.println("Error_catalog_existed");
                    System.out.println("Please_input_new_catalog:");
                } else
                    break;
            }

            bw.newLine();
            bw.write(inputCategory);
            System.out.println("Add_catalog_" + inputCategory + "_success");
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        goBack();
    }

    // Add_catalog_Fruit_success
    // Error_catalog_too_long Please_input_new_catalog:
    public static void Function_9() {

        System.out.println("[Catalog]");
        for (int i = 0; i < categories.size(); i++) {
            System.out.println(categories.get(i));
        }
        goBack();
    }

    public static void Function_10() {
        printFiledStatus();
        System.out.println();

        showName = askZeroOrOne("New_show_name(0/1):");
        showBrand = askZeroOrOne("New_show_brand(0/1):");
        showCatalog = askZeroOrOne("New_show_catalog(0/1):");
        showCount = askZeroOrOne("New_show_count(0/1):");
        showWeight = askZeroOrOne("New_show_weight(0/1):");
        showPrice = askZeroOrOne("New_show_price(0/1):");

        saveConfig();
        System.out.println();

        printFiledStatus();

        System.out.println();

        goBack();

    }

    public static void Function_11() {
        System.out.printf("show_defalt_perpage:%d\n", showDefaultPerpage);
        System.out.println("new_show_defalt_perpage:");

        String input = sc.nextLine();
        int value = Integer.parseInt(input);

        showDefaultPerpage = value;

        System.out.printf("show_defalt_perpage:%d\n", showDefaultPerpage);

        saveConfig();
        loadConfig();

        goBack();
    }

    public static void Function_12() {
        System.out.println("show_sort_order:" + showSortOrder + "\nPlease_input_new_sort_order:");

        while (true) {
            String input = sc.nextLine();
            if (input.equals("asc")) {
                showSortOrder = "asc";
                break;
            } else if (input.equals("des")) {
                showSortOrder = "des";
                break;
            } else {
                System.out.println("Input_error_plaese_input_asc_or_des:");
            }
        }

        saveConfig();
        System.out.println("show_sort_order:" + showSortOrder);
        goBack();
    }

    public static void Function_13() {
        System.out.println("[1].ID [2].Name [3].Brand [4].Catalog [5].Count [6].Weight [7].Price\n" + //
                "[0].Go_back_to_main_menu [99].Exit_system");
                String displayName = "";
        while (true) {
            String input = sc.nextLine().trim();
            

            switch (input) {
                case "1":
                    showSortField = "id";
                    displayName = "ID";
                    break;
                case "2":
                    showSortField = "name";
                    displayName = "Name";
                    break;
                case "3":
                    showSortField = "brand";
                    displayName = "Brand";
                    break;
                case "4":
                    showSortField = "catalog";
                    displayName = "Catalog";
                    break;
                case "5":
                    showSortField = "count";
                    displayName = "Count";
                    break;
                case "6":
                    showSortField = "weight";
                    displayName = "Weight";
                    break;
                case "7":
                    showSortField = "price";
                    displayName = "Price";
                    break;
                case "0":
                    showMain();
                    return;
                case "9":
                    System.exit(0);
                default:
                    System.out.println("Error_wrong_command");
                    System.out.println("Please_enter_again:");
                    continue;
            }
            saveConfig();
            System.out.println("Sorted_by:" + displayName);
            goBack();
            return;
        }
        


    }

    public static void Function_14() {
        System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", "[ID]", "[Name]", "[Brand]", "[Catalog]",
                "[Count]", "[Weight]", "[Price]");
        for (int i = 0; i < dataList.size(); i++) {
            String[] item = dataList.get(i);
            System.out.printf("%-4s %-12s %-12s %-12s %-7s %-8s %-7s\n", item[0], item[1], item[2], item[3], item[4],
                    item[5], item[6]);

        }
        goBack();

    }

    public static void Function_15() {
        System.out.println("Please_confirm_data_optimize_y_or_n:\n");
        String input = sc.nextLine();
        if (input.equalsIgnoreCase("y")) {
            try {
                BufferedWriter br = new BufferedWriter(new FileWriter("data.txt"));
                for (int j = 0; j < dataList.size(); j++) {
                    String[] pair = dataList.get(j);
                    br.write(String.format("%s %s %s %s %s %s %s",
                            pair[0], pair[1], pair[2], pair[3], pair[4], pair[5], pair[6]));
                    br.newLine();
                }

                br.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            System.out.println("Data_optimize_success");
        } else if (input.equalsIgnoreCase("n")) {
            System.out.println("Data_optimize_denied");
        }
        return;
    }

    public static void Function_16() {
        Collections.sort(accounts, (a, b) -> a[0].compareTo(b[0]));
        System.out.printf("%-12s %-10s\n", "[Account]", "[Password]");

        for (int i = 0; i < accounts.size(); i++) {
            String[] line = accounts.get(i);
            System.out.printf("%-12s %-10s", line[0], line[1]);
            if (i != accounts.size())
                System.out.println();
        }
        goBack();

    }

    public static void Function_17() {

        System.out.println("New_account:");
        String acc = sc.nextLine().trim();

        System.out.println("New_password:");
        String pass = sc.nextLine().trim();

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("account.txt", true));
            bw.newLine();
            bw.write(acc + " " + pass);
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        loadAccounts();
        goBack();

    }

    public static void Function_18() {
        System.out.println("Delete_account:");
        int i = 0;
        while (true) {
            String acc = sc.nextLine().trim();
            boolean FOUND = false;
            for (i = 0; i < accounts.size(); i++) {
                String[] line = accounts.get(i);
                if (acc.equals(line[0])) {
                    FOUND = true;
                    break;
                }
            }

            if (FOUND) {
                accounts.remove(i);
                System.out.println("Delete_account_success");
                break;
            }

            else if (!FOUND) {
                System.out.println("No_account_please_try_again:");
            }
        }

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("account.txt"));

            for (int j = 0; j < accounts.size(); j++) {
                String[] pair = accounts.get(j);
                bw.write(pair[0] + " " + pair[1]);
                bw.newLine();

            }
            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        loadAccounts();

        goBack();

    }

    public static void Function_19() {
        System.out.println("Modify_account:");
        String input;
        boolean FOUND = false;
        String acc, pass;
        int i = 0;
        while (true) {
            input = sc.nextLine();
            for (i = 0; i < accounts.size(); i++) {
                String[] line = accounts.get(i);

                if (input.equals(line[0])) {
                    FOUND = true;
                    System.out.println("New_account:");
                    acc = sc.nextLine().trim();

                    System.out.println("New_password:");
                    pass = sc.nextLine().trim();

                    accounts.remove(i);
                    line[0] = acc;
                    line[1] = pass;
                    accounts.add(line);
                    System.out.println("Modify_account_success");
                    break;
                }

            }

            if (FOUND) {
                goBack();
                break;
            } else {
                System.out.println("No_account_please_try_again:");
            }

        }
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("account.txt"));

            for (int j = 0; j < accounts.size(); j++) {
                String[] pair = accounts.get(j);
                bw.write(pair[0] + " " + pair[1]);
                bw.newLine();

            }
            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        loadAccounts();

    }

    public static void Function_20() {
        System.out.println("Please_confirm_to_logout_y_or_n:");

        while (true) {
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("y")) {
                loginProcess();
                showMain();
                return;
            } else if (input.equalsIgnoreCase("n")) {
                showMain();
                return;
            } else {
                System.out.println("Error_input");
                System.out.println("Please_input_again:");
            }
        }
    }

    public static void readCommands() {
        String cmd;
        cmd = sc.nextLine().trim();
        switch (cmd) {
            case "0":
                showMain();
                break;

            case "1":
                Function_1();
                break;
            case "2":
                Function_2();
                break;
            case "3":
                Function_3();
                break;
            case "4":
                Function_4();
                break;
            case "5":
                Function_5();
                break;
            case "6":
                Function_6();
                break;
            case "7":
                Function_7();
                break;
            case "8":
                Function_8();
                break;
            case "9":
                Function_9();
                break;
            case "10":
                Function_10();
                break;
            case "11":
                Function_11();
                break;
            case "12":
                Function_12();
                break;
            case "13":
                Function_13();
                break;
            case "14":
                Function_14();
                break;
            case "15":
                Function_15();
                break;
            case "16":
                Function_16();
                break;
            case "17":
                Function_17();
                break;
            case "18":
                Function_18();
                break;
            case "19":
                Function_19();
                break;
            case "20":
                Function_20();
                break;
            case "99":
                System.exit(0);
                break;
            default:
                System.out.println("Error_wrong_command\n" +
                        "Please_enter_again:");
                break;
        }
    }

    public static boolean login() {

        System.out.println("Account:");
        String inputAcc = sc.nextLine().trim();

        System.out.println("Password:");
        String inputPass = sc.nextLine().trim();

        System.out.println("Verify_string:" + verifyString);
        System.out.println("Input_Verify_string:");
        String inputVerify = sc.nextLine().trim();

        boolean isAccountMatch = false;
        for (int i = 0; i < accounts.size(); i++) {
            String[] pair = accounts.get(i);
            if (pair[0].equals(inputAcc) && pair[1].equals(inputPass)) {
                isAccountMatch = true;
                break;
            }

        }

        if (isAccountMatch && inputVerify.equals(verifyString)) {
            System.out.println("Login_success");
            return true;
        }

        else {
            System.out.println("Error_wrong_account_password_or_verify_string");
            return false;
        }
    }

    public static void loadCategories() {
        categories.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("catalog.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    categories.add(line);
                }
            }
            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        Collections.sort(categories, (a, b) -> a.compareTo(b));
    }

    public static void loadAccounts() {
        accounts.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("account.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] pair = line.split("\\s+");
                    accounts.add(pair);
                }
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadData() {
        dataList.clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("data.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] item = line.split("\\s+");
                    dataList.add(item);
                }
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadConfig() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("config.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty())
                    continue;

                String[] parts = line.split("[:=\\s]+");
                if (parts.length < 2)
                    continue;

                String key = parts[0].trim();
                String val = parts[1].trim();

                switch (key) {
                    case "used_last_id":
                        usedLastId = Integer.parseInt(val);
                        break;
                    case "show_sort_field":
                        showSortField = val;
                        break;
                    case "show_weght":
                        showWeight = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_sort_order":
                        showSortOrder = val;
                        break;
                    case "show_name":
                        showName = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_price":
                        showPrice = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_catalog":
                        showCatalog = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_count":
                        showCount = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_brand":
                        showBrand = val.equalsIgnoreCase("true") || val.equals("1");
                        break;
                    case "show_default_perpage":
                        showDefaultPerpage = Integer.parseInt(val);
                        break;
                    case "verify_string":
                        verifyString = val;
                        break;

                }

                if (line.startsWith("verify_string")) {

                    verifyString = parts[1].trim();
                    break;
                }

            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        try {
            ArrayList<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader("config.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.startsWith("used_last_id")) {
                    lines.add("used_last_id: " + usedLastId);
                } else if (trimmed.startsWith("show_sort_field")) {
                    lines.add("show_sort_field: " + showSortField);
                } else if (trimmed.startsWith("show_weight")) {
                    lines.add("show_weight: " + showWeight);
                } else if (trimmed.startsWith("show_sort_order")) {
                    lines.add("show_sort_order: " + showSortOrder);
                } else if (trimmed.startsWith("show_name")) {
                    lines.add("show_name: " + showName);
                } else if (trimmed.startsWith("show_price")) {
                    lines.add("show_price: " + showPrice);
                } else if (trimmed.startsWith("show_catalog")) {
                    lines.add("show_catalog: " + showCatalog);
                } else if (trimmed.startsWith("show_count")) {
                    lines.add("show_count: " + showCount);
                } else if (trimmed.startsWith("show_brand")) {
                    lines.add("show_brand: " + showBrand);
                } else if (trimmed.startsWith("show_default_perpage")) {
                    lines.add("show_default_perpage: " + showDefaultPerpage);
                } else
                    lines.add(line);
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter("config.txt"));
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void printFiledStatus() {
        System.out.println("[1].Show_name:" + (showName ? 1 : 0)
                + " [2].Show_brand:" + (showBrand ? 1 : 0)
                + " [3].Show_catalog:" + (showCatalog ? 1 : 0)
                + " [4].Show_count:" + (showCount ? 1 : 0)
                + " [5].Show_weight:" + (showWeight ? 1 : 0)
                + " [6].Show_price:" + (showPrice ? 1 : 0));

    }

    public static boolean askZeroOrOne(String prompt) {
        System.out.println(prompt);
        while (true) {
            String input = sc.nextLine().trim();
            if (input.equals("1")) {
                return true;
            } else if (input.equals("0")) {
                return false;
            } else
                System.out.println("Input_error_plaese_input_0_or_1:");

        }

    }

    public static ArrayList<String[]> getSortedList(){
        ArrayList <String[]> sortedList = new ArrayList<>(dataList);
        
        Collections.sort(sortedList, (a,b) ->{
            int cmp=0;
            switch(showSortField.toLowerCase()){
                case "id":
                    cmp = a[0].compareTo(b[0]); break;
                case "name": cmp = a[1].compareTo(b[1]) ;break;
                case "brand": cmp = a[2].compareTo(b[2]) ;break;
                case "catalog": cmp = a[3].compareTo(b[3]) ;break;
                case "count": Integer.compare(Integer.parseInt(a[4]), Integer.parseInt(b[4])) ;break;
                case "weight": Integer.compare(Integer.parseInt(a[5]), Integer.parseInt(b[5])) ;break;
                case "price": Integer.compare(Integer.parseInt(a[6]), Integer.parseInt(b[6])) ;break;
            }//switch
            if(cmp==0) return a[0].compareTo(b[0]);
            return showSortOrder.equalsIgnoreCase("desc") ? -cmp : cmp;
        });//collections
        return sortedList;
    
    }//getSortedList

    public static void printTable(ArrayList<String[]> sortedList){
        System.out.printf("%-4s %s%s%s%s%s%s\n", "[ID]", showName ? String.format("%-12s ", "[Name]"): ""
                                                     ,showBrand ? String.format("%-12s ", "[Brand]"): ""
                                                    ,showCatalog ? String.format("%-12s ", "[Catalog]"): ""
                                                ,showCount ? String.format("%-7s ", "[Count]"): ""
                                            ,showWeight ? String.format("%-8s ", "[Weight]"): ""  
                                        ,showPrice ? String.format("%-7s ", "[Price]"): "");
        for(int i=0; i<sortedList.size();i++){
            String [] lines = sortedList.get(i);
                System.out.printf("%-4s %s%s%s%s%s%s\n", lines[0], showName ? String.format("%-12s ", lines[1]): ""
                                                     ,showBrand ? String.format("%-12s ",lines[2]): ""
                                                    ,showCatalog ? String.format("%-12s ", lines[3]): ""
                                                ,showCount ? String.format("%-7s ", lines[4]): ""
                                            ,showWeight ? String.format("%-8s ", lines[5]): ""  
                                        ,showPrice ? String.format("%-7s ", lines[6]): "");
            
        }
        return ;
    }
}
