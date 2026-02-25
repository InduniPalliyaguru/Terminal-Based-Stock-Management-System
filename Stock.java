import java.util.*;
class Stock {
    static String storedUserName = "induni";
    static String storedPassword = "1234";
    static String[][] suppliers = new String[3][2];
    static int supplierCount = 0;
    static String[] items = new String[3];
    static int itemCount = 0;
    static String[][] addingItems = new String[3][7];
    static int addingCount = 0;
    
    public static void main(String[] args) {
        login();
    }

    public static void login() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        String user = " ";
        String pw = " ";
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                         LOGIN PAGE                         |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        while (!user.equals(storedUserName)) {
            System.out.print("User Name  : ");
            user = input.next();

            if (user.equals(storedUserName)) {
                while (!pw.equals(storedPassword)) {
                    System.out.println(); 
                    System.out.print("Password   : ");
                    pw = input.next();

                    if (pw.equals(storedPassword)) {
                        homePage();
                    } else {
                        System.out.println("Password is incorrect. Please try again!");
                    }
                }
            } else {
                System.out.println("User name is invalid. Please try again!");
            }
        } 
    }
    
    public static void homePage() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|           WELCOME TO IJSE STOCK MANAGEMENT SYSTEM          |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        System.out.println("[1] Change the Credentials           [2] Supplier Manage");
        System.out.println("[3] Stock Manage                     [4] Log Out");
        System.out.println("[5] Exit the system");
        System.out.println();
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();

            switch (option) {
            case 1-> changeCredentials();
            case 2-> supplierManage();
            case 3-> stockManage();
            case 4-> login();
            case 5-> exitSystem();
            }
    }

    public static void stockManage() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       STOCK MANAGEMENT                     |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        System.out.println("[1] Manage Item Categories                 [2] Add Item");
        System.out.println("[3] Get Items Supplier Wise                [4] View Items");
        System.out.println("[5] Rank Items Per Unit Price              [6] Home Page");
        System.out.println();
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();

        switch (option) {
            case 1-> manageItemCategories();
            case 2-> addItems();
            case 3-> getItemsSupplierWise();
            case 4-> viewItems();
            case 5-> rankItemsPerUnit();
            case 6-> homePage();
        }
    }

    public static void rankItemsPerUnit() {
        clearConsole();
        swapByUnitPrice();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                      RANKED UNIT PRICE                     |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        System.out.printf("+-------------+---------------+--------------------+---------------+--------------+-----------------+\n");
        System.out.printf("|     SID     |     CODE      |        DESC        |     PRICE     |      QTY     |        CAT      |\n");
        System.out.printf("+-------------+---------------+--------------------+---------------+--------------+-----------------+\n");
        for (int i = 0; i < addingCount; i++) {
            System.out.printf("| %-11s | %-13s | %-18s | %13.2f | %12s | %-15s |\n",
            addingItems[i][0],addingItems[i][2],addingItems[i][3],Double.parseDouble(addingItems[i][4]),Integer.parseInt(addingItems[i][5]),addingItems[i][6]);
        }
        System.out.printf("+-------------+---------------+--------------------+---------------+--------------+-----------------+\n");
        System.out.print("Do you want to go stock manage (Y/N) ? ");
        char option = input.next().charAt(0);

        switch (option) {
            case 'y'-> stockManage();
            case 'n'-> rankItemsPerUnit();
            case 'Y'-> stockManage();
            case 'N'-> rankItemsPerUnit();
        }
    }

    public static void swapByUnitPrice() {
        for (int i = 0; i < addingCount; i++) {
            for (int j = i+1; j<addingCount; j++) {
                double price1 = Double.parseDouble(addingItems[i][4]);
                double price2 = Double.parseDouble(addingItems[j][4]);

                if (price1 > price2) {
                    String[] temp = addingItems[i];
                    addingItems[i] = addingItems[j];
                    addingItems[j] = temp;
                }
            }
        }
    }

    public static void viewItems() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                         VIEW ITEMS                         |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        boolean isAdded = false;

        if (items.length != 0) {
            for (int i = 0; i < itemCount; i++) {
                System.out.println(items[i] + ":");

                System.out.printf("+-------------+---------------+--------------------+---------------+-------------------+\n");
                System.out.printf("|     SID     |     CODE      |        DESC        |     PRICE     |        QTY        |\n");
                System.out.printf("+-------------+---------------+--------------------+---------------+-------------------+\n");
                for (int k = 0; k < addingCount; k++) {
                    if (items[i] == addingItems[k][6]) {
                        System.out.printf("| %-11s | %-13s | %-18s | %13.2f | %-17d |\n",
                        addingItems[k][0],addingItems[k][2],addingItems[k][3],Double.parseDouble(addingItems[k][4]),Integer.parseInt(addingItems[k][5]));
                    }
                }
                System.out.printf("+-------------+---------------+--------------------+---------------+-------------------+\n");
                System.out.println();
            }
        } else {
            System.out.println("No Items Found!");
        }
        System.out.print("Do you want to go stock manage (Y/N) ? ");
        char option = input.next().charAt(0);

        switch (option) {
            case 'y'-> stockManage();
            case 'n'-> viewItems();
            case 'Y'-> stockManage();
            case 'N'-> viewItems();
        }
    }

    public static void getItemsSupplierWise() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       SEARCH SUPPLIER                      |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean isAdded = true;
        while (true) {
            System.out.print("Enter Supplier ID    : ");
            String id = input.next();
            for (int i = 0; i < addingCount; i++) {
                if (addingItems[i][0].equals(id)) {
                    System.out.println("Supplier Name      : " + addingItems[i][1]);
                    System.out.println();

                    System.out.printf("+---------------+------------------+-------------------+-------------------+------------------------+\n");
                    System.out.printf("|   ITEM CODE   |   DESCRIPTION    |    UNITE PRICE    |   QTY ON HAND     |        CATEGORY        |\n");
                    System.out.printf("+---------------+------------------+-------------------+-------------------+------------------------+\n");
         
                    for (int j = 0; j<addingCount; j++) {
                        if (addingItems[j][0].equals(id)) {
                            System.out.printf("| %-13s | %-16s | %17.2f | %-17d | %-22s |\n",
                            addingItems[j][2],addingItems[j][3],Double.parseDouble(addingItems[j][4]),Integer.parseInt(addingItems[j][5]),addingItems[j][6]);
                        }
                    }
                    System.out.printf("+---------------+------------------+-------------------+-------------------+------------------------+\n");
                    
                    System.out.print("added Successfully! Do you want to add another search (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> getItemsSupplierWise();
                        case 'n'-> stockManage();
                        case 'Y'-> getItemsSupplierWise();
                        case 'N'-> stockManage();
                    }
                    isAdded = false;
                }
            }
            if (isAdded) {
                System.out.println("Can't find supplier id. try again!");
            }
        }

    }

    public static void addItems() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                          ADD ITEM                          |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        if (itemCount == 0) {
            System.out.println("OOPS! It seems that you don't have any item categories in the system.");
            System.out.print("Do you want to add a new item category? (Y/N) ");
            char option = input.next().charAt(0);

            switch (option) {
                case 'y'-> addNewItemCategory();
                case 'n'-> addItems();
                case 'Y'-> addNewItemCategory();
                case 'N'-> addItems();
            }
        }
        if (supplierCount == 0) {
            System.out.println("OOPS! It seems that you don't have any suppliers in the system.");
            System.out.print("Do you want to add a new supplier? (Y/N) ");
            char option = input.next().charAt(0);

            switch (option) {
                case 'y'-> addSupplier();
                case 'n'-> addItems();
                case 'Y'-> addSupplier();
                case 'N'-> addItems();
            }
        }
        if (addingCount == addingItems.length) {
            addingItems = resizeAddingItemsArray();
        }
        while (true) {
            System.out.print("Item Code    : ");
            String itCode = input.next();
            boolean exists = false;
            for(int i = 0; i<addingCount; i++) {
                if(addingItems[i][2].equals(itCode)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("Already exists. try another item code!");
            } else {
                addingItems[addingCount][2] = itCode;
                System.out.println("Suppliers List  : ");
                supplierTable();
                System.out.print("\nEnter the supplier number > ");
                int sNum = input.nextInt();
                addingItems[addingCount][0] = suppliers[sNum-1][0];
                addingItems[addingCount][1] = suppliers[sNum-1][1];
                System.out.println("Item Categories  :");
                itemsTable();
                System.out.print("\nEnter the category number > ");
                int iNum = input.nextInt();
                addingItems[addingCount][6] = items[iNum-1];
                System.out.println("\n");
                System.out.print("Description   :");
                String des = input.next();
                addingItems[addingCount][3] = des;
                System.out.print("Unit Price    :");
                Double price = input.nextDouble();
                addingItems[addingCount][4] = Double.toString(price);
                System.out.print("Qty on hand   :");
                int qty = input.nextInt();
                addingItems[addingCount][5] = Integer.toString(qty);

                addingCount++;
                System.out.print("Added Successfully! Do you want to add another item (Y/N) ? ");
                char option = input.next().charAt(0);

                switch (option) {
                    case 'y'-> addItems();
                    case 'n'-> stockManage();
                    case 'Y'-> addItems();
                    case 'N'-> stockManage();
                }
            }
        }

    }

    public static String[][] resizeAddingItemsArray() {
        String[][] newAddingItems = new String[addingItems.length*2][7];
        for (int i = 0; i < addingCount; i++) {
            newAddingItems[i] = addingItems[i];
        }
        return newAddingItems;
    }

    public static void manageItemCategories() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                    MANAGE ITEM CATEGORY                    |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        System.out.println("[1] Add New Item Category           [2] Delete Item Category");
        System.out.println("[3] Update Item Category            [4] Stock Management");
        System.out.println();
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();

        switch (option) {
            case 1-> addNewItemCategory();
            case 2-> deleteItemCategory();
            case 3-> updateItemCategory();
            case 4-> stockManage();
        }
    }

    public static void updateItemCategory() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                    UPDATE ITEM CATEGORY                    |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean isAdded = true;
        while (true) {
            System.out.print("Enter item category: ");
            String it = input.next();
            for (int i = 0; i < itemCount; i++) {
                if (items[i].equals(it)) {
                    System.out.println();
                    System.out.print("Enter the new item category: ");
                    String newItem = input.next();
                    items[i] = newItem;

                    System.out.print("Updated Successfully! Do you want to update another item category (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> updateItemCategory();
                        case 'n'-> manageItemCategories();
                        case 'Y'-> updateItemCategory();
                        case 'N'-> manageItemCategories();
                    }
                    isAdded = false;
                }
            }
            if (isAdded) {
                System.out.println("Can't find item category. try again!");
            }
        }
    }

    public static void deleteItemCategory() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                    DELETE ITEM CATEGORY                    |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean deleted = true;
        while (true) {
            System.out.print("Enter the Item Category: ");
            String it = input.next();
            for (int i = 0; i < itemCount; i++) {
                if (items[i].equals(it)) {
                    for (int j = i; j < itemCount-1; j++) {
                        items[j] = items[j+1];
                    }
                    items[itemCount-1] = null;
                    itemCount--;

                    System.out.print("Deleted Successfully! Do you want to delete another item category (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> deleteItemCategory();
                        case 'n'-> manageItemCategories();
                        case 'Y'-> deleteItemCategory();
                        case 'N'-> manageItemCategories();
                    }
                    deleted = false;
                }
            }
            if (deleted) {
                System.out.println("Can't find item category. try again!");
            }
        }
    }

    public static void addNewItemCategory() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                      ADD ITEM CATEGORY                     |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        if (items.length == itemCount) {
            items = resizeItemsArray();
        }

        while (true) {
            System.out.print("Enter the new item category: ");
            String it = input.next();
            boolean exists = false;
            for (int i = 0; i < itemCount; i++) {
                if (items[i].equals(it)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("Already exists. try another item category!");
            } else {
                items[itemCount] = it;
                itemCount++;

                System.out.print("Added Successfully! Do you want to add another category (Y/N) ? ");
                char option = input.next().charAt(0);

                switch (option) {
                    case 'y'-> addNewItemCategory();
                    case 'n'-> manageItemCategories();
                    case 'Y'-> addNewItemCategory();
                    case 'N'-> manageItemCategories();
                }
            }
        }
    }

    public static void itemsTable() {

        System.out.printf("+---------------+-------------------------------------+\n");
        System.out.printf("|       #       |            CATEGORY NAME            |\n");
        System.out.printf("+---------------+-------------------------------------+\n");
        int k = 1;
        for (int i = 0; i < itemCount; i++) {
                System.out.printf("|     %-6d    |     %-29s   |\n", k ,items[i]);
                k++;
        }
        System.out.printf("+---------------+-------------------------------------+\n");
        System.out.println();

    }

    public static String[] resizeItemsArray() {
        String[] newItems = new String[items.length*2];
        for (int i = 0; i < items.length; i++) {
            newItems[i] = items[i];
        }
        return newItems;
    }

    public static void supplierManage() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       SUPPLIER MANAGE                      |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        System.out.println("[1] Add Supplier                     [2] Update Supplier");
        System.out.println("[3] Delete Supplier                  [4] View Supplier");
        System.out.println("[5] Search Supplier                  [6] Home Page");
        System.out.println();
        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();

        switch (option) {
            case 1-> addSupplier();
            case 2-> updateSuplier();
            case 3-> deleteSupplier();
            case 4-> viewSupplier();
            case 5-> searchSupplier();
            case 6-> homePage();
        }
    }

    public static void searchSupplier() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       SEARCH SUPPLIER                      |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean isAdded = true;
        while (true) {
            System.out.print("Supplier ID    : ");
            String id = input.next();
            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0].equals(id)) {
                    System.out.println("Supplier Name  : " + suppliers[i][1]);
                    System.out.println();

                    System.out.print("added Successfully! Do you want to add another find (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> searchSupplier();
                        case 'n'-> supplierManage();
                        case 'Y'-> searchSupplier();
                        case 'N'-> supplierManage();
                    }
                    isAdded = false;
                }
            }
            if (isAdded) {
                System.out.println("Can't find supplier id. try again!");
            }
        }
    }

    public static void viewSupplier() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                        VIEW SUPPLIER                       |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        supplierTable();
        System.out.print("Do you want to go supplier manage page (Y/N) ? ");
        char option = input.next().charAt(0);

        switch (option) {
            case 'y'-> supplierManage();
            case 'n'-> viewSupplier();
            case 'Y'-> supplierManage();
            case 'N'-> viewSupplier();
        }
    }

    public static void supplierTable() {
    
        System.out.printf("+---------------+---------------------------+-------------------------------------+\n");
        System.out.printf("|       #       |        SUPPLIER ID        |            SUPPLIER NAME            |\n");
        System.out.printf("+---------------+---------------------------+-------------------------------------+\n");
        int k = 1;
        for (int i = 0; i < supplierCount; i++) {
                System.out.printf("|     %-6d    |    %-21s  |     %-29s   |\n", k ,suppliers[i][0],suppliers[i][1]);
                k++;
        }
        System.out.printf("+---------------+---------------------------+-------------------------------------+\n");
        System.out.println();
    }

    public static void deleteSupplier() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       DELETE SUPPLIER                      |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean deleted = true;
        while (true) {
            System.out.print("Supplier ID    : ");
            String id = input.next();
            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0].equals(id)) {
                    for (int j = i; j < supplierCount-1; j++) {
                        suppliers[j][0] = suppliers[j+1][0];
                        suppliers[j][1] = suppliers[j+1][1];
                    }
                    suppliers[supplierCount-1][0] = null;
                    suppliers[supplierCount-1][1] = null;
                    supplierCount--;

                    System.out.print("Deleted Successfully! Do you want to delete another supplier (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> deleteSupplier();
                        case 'n'-> supplierManage();
                        case 'Y'-> deleteSupplier();
                        case 'N'-> supplierManage();
                    }
                    deleted = false;
                }
            }
            if (deleted) {
                System.out.println("Can't find supplier id. try again!");
            }
        }
    }

    public static void updateSuplier() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                       UPDATE SUPPLIER                      |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        boolean isAdded = true;
        while (true) {
            System.out.print("Supplier ID    : ");
            String id = input.next();
            for (int i = 0; i < supplierCount; i++) {
                if (suppliers[i][0].equals(id)) {
                    System.out.println("Supplier Name  : " + suppliers[i][1]);
                    System.out.println();
                    System.out.print("Enter the new supplier name: ");
                    String newName = input.next();
                    suppliers[i][1] = newName;

                    System.out.print("Updated Successfully! Do you want to update another supplier (Y/N) ? ");
                    char option = input.next().charAt(0);

                    switch (option) {
                        case 'y'-> updateSuplier();
                        case 'n'-> supplierManage();
                        case 'Y'-> updateSuplier();
                        case 'N'-> supplierManage();
                    }
                    isAdded = false;
                }
            }
            if (isAdded) {
                System.out.println("Can't find supplier id. try again!");
            }
        }
    }
    
    public static void addSupplier() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                         ADD SUPPLIER                       |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();
        
        if (supplierCount == suppliers.length) {
            suppliers = resizeSuppliersArray();
        }
        while (true) {
            System.out.print("Supplier ID    : ");
            String id = input.next();
            boolean exists = false;
            for (int i = 0; i<supplierCount; i++) {
                if (suppliers[i][0].equals(id)) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("Already exists. try another supplier id!");
            } else {
                suppliers[supplierCount][0] = id;
                System.out.print("Supplier Name  : ");
                suppliers[supplierCount][1] = input.next();
                supplierCount++;
                
                System.out.print("Added Successfully! Do you want to add another supplier (Y/N) ? ");
                char option = input.next().charAt(0);

                switch (option) {
                    case 'y'-> addSupplier();
                    case 'n'-> supplierManage();
                    case 'Y'-> addSupplier();
                    case 'N'-> supplierManage();
                }
            }
        }
    }

    public static String[][] resizeSuppliersArray() {
        String[][] newSuppliers = new String[suppliers.length*2][2];
        for (int i = 0; i<suppliers.length; i++) {
            newSuppliers[i] = suppliers[i];
        }
        return newSuppliers;
    }

    public static void changeCredentials() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.printf("|                      CREDENTIAL MANAGE                     |%n");
        System.out.printf("+------------------------------------------------------------+%n");
        System.out.println();

        String user = " ";
        String pw = " ";
        while (!user.equals(storedUserName)) {
            System.out.print("Please enter the user name to verify it's you: ");
            user = input.next();

            if(user.equals(storedUserName)) {
                System.out.println("Hey " + storedUserName);
                while (!pw.equals(storedPassword)) {
                    System.out.print("Enter your current password: ");
                    pw = input.next();

                    if (pw.equals(storedPassword)) {
                        newPassword();
                    } else {
                        System.out.println("incorrect password. try again!");
                    }
                }
            } else {
                System.out.println("invalid user name. try again!");
            }
        }
    }

    public static void newPassword() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your new password: ");
        String newPw = input.next();
        storedPassword = newPw;
        System.out.print("Password changed successfully! Do you want to go home page (Y/N) ? : ");
        char option = input.next().charAt(0);

        switch (option) {
            case 'y'-> homePage();
            case 'n'-> changeCredentials();
            case 'Y'-> homePage();
            case 'N'-> changeCredentials();
        }
    }

    public static void exitSystem() {
        clearConsole();
        Scanner input = new Scanner(System.in);
        System.out.println("Exiting the system.....");
        System.out.println("Press return to continue");
        input.nextLine();
        System.exit(0);
        return;
    }

    private final static void clearConsole() {
        final String os = System.getProperty("os.name");
        try {
            if (os.equals("Linux")) {
            System.out.print("\033\143");
        } else if (os.equals("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
        }catch (final Exception e) {
            //handle the exception
            System.err.println(e.getMessage());
        }
    }
}