# Paws Pet Shop

A desktop inventory system for a small pet shop, written in Java with a Swing interface. A manager logs in to create cashier accounts; cashiers log in to add, edit, delete and search the products on sale.

Built as a coursework project for my HND in Computing & Software Engineering.

![Paws Pet Shop dashboard](docs/screenshots/dashboard.png)

## The problem

A small shop that keeps its stock list in a notebook or a loose spreadsheet has no control over who changes it and no quick way to look an item up at the counter. Paws gives the shop one screen for the product list, a search box, and separate logins for the manager and the cashiers.

## Features

- **Two roles.** The manager can create cashier accounts and open the dashboard. Cashiers can only reach the dashboard.
- **Product management.** Add, update and delete products, each with an ID, name, price, description and category (pet toys, harnesses, cages, grooming products, collars, food).
- **Click to edit.** Clicking a row in the table loads that product into the form, ready to update or delete.
- **Search.** Find products by ID or name.
- **Saved between sessions.** Products and cashier accounts are kept in plain text files, so no database is needed.

## Tech stack

| Part | Technology |
|---|---|
| Language | Java (JDK 21) |
| Interface | Java Swing (`JFrame`, `JPanel`, `JTable`, `CardLayout`), Nimbus look and feel |
| Storage | Comma-separated text files read and written with `java.io` |
| IDE / build | Apache NetBeans 24 (Ant project) |

## How it is built

| File | What it does |
|---|---|
| `PawsShopSystem.java` | Main window. Holds the logged-in user and role, and switches between screens with a `CardLayout`. |
| `LoginPanel.java` | Login screen with separate manager and cashier sign-in. |
| `ManagerPanel.java` | Manager menu: create a cashier account, open the dashboard, log out. |
| `DashboardF.java` | Product screen: form, table, and the add / update / delete / search logic. |
| `FileHandler.java` | Saves and checks cashier accounts in `cashiers.txt`. |

Data files, in the project folder:

- `data.txt` holds one product per line: `id,name,price,description,category`
- `cashiers.txt` holds one cashier per line: `username,password`

## Running it

**In NetBeans (easiest)**

1. Open NetBeans, choose **File > Open Project** and select this folder.
2. Press **Run** (F6).

**From the command line**

```
javac -d build/classes src/ThePawsShop/*.java
java -cp build/classes ThePawsShop.PawsShopSystem
```

Run it from the project folder, because the program looks for `data.txt` and `cashiers.txt` there.

### Demo logins

| Role | Username | Password |
|---|---|---|
| Manager | `admin` | `admin` |
| Cashier | `cashier` | `cashier123` |

## Known limitations and what I would do next

This was an early project, written to practise Swing and file handling. The gaps I am aware of:

- **Passwords are stored as plain text**, and the manager login is written into the code. Next step: hash the passwords and store all accounts the same way.
- **Text files instead of a database.** A comma inside a product description breaks the line format. Next step: move to SQLite or MySQL through JDBC.
- **No input validation.** Price is not checked to be a number and duplicate IDs are allowed.
- **Cancelling a login prompt causes an error**, because the empty input is not checked.
- **Search is case-sensitive.**
- **Errors are caught but not shown** to the user when a file cannot be read or written.
- **No stock quantities or sales.** Adding quantity, a sale screen and a low-stock report would turn this from a product list into a real point-of-sale tool.

## Author

J.D.S.M. Sithuruwan
