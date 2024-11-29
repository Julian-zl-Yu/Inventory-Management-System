# Inventory Management System 

## Overview
The application is designed to help store managers efficiently track and manage inventory levels. It allows users to add, remove, view, and update items, enabling more informed decision-making through effective inventory monitoring and easy adjustments. 
I am interested in this project because I want to start my own business one day in the future, and I can apply computer knowledge to it. Developing this application will enhance my programming skills and prepare me for designing similar features for online stores.

## User Stories
- As a user, I want to be able to **add** new items to the inventory, including the item name, price, and quantity.
- As a user, I want to be able to **view** the list of available items in the inventory, including their names, prices, and quantities.
- As a user, I want to be able to **remove** items from the inventory. 
- As a user, I want to be able to **make changes** to items in the inventory, including changes to their names, prices, and quantities.
- As a user, when I start the application, I want to be given the option to save all items in my inventory to file.
- As a user, when I start the application, I want to be given the option to load my inventory from file. 

## Instructions for End User
- You can access the inventory page and view all items in the current inventory by clicking the "view inventory" button in the menu after application runs
- You can add an item to the inventory by clicking the "add item" button in the menu after application runs
- You can remove an item in the inventory by double clicking an item 
- You can highlight all the items in the inventory with quantity below a threshold by clicking the "highlight items" button on the inventory page 
- You can locate my visual component by finding all the images in the "images" folder 
- You can save the state of my application by clicking the "save" button on the inventory page 
- You can reload the state of my application by clicking the "load" button on the inventory page 

## Phase 4: Task 2
```plaintext
Log events:
Wed Nov 27 12:32:45 PST 2024
Item added: A | Price: 2.23 | Quantity: 3
Wed Nov 27 12:32:53 PST 2024
Item added: B | Price: 5.678 | Quantity: 23
Wed Nov 27 12:33:00 PST 2024
Item added: C | Price: 14.0 | Quantity: 1
Wed Nov 27 12:33:25 PST 2024
Item removed: C
Wed Nov 27 12:33:34 PST 2024
Item added: C | Price: 25.0 | Quantity: 212
Wed Nov 27 12:33:42 PST 2024
Item added: D | Price: 1.23 | Quantity: 14
Wed Nov 27 12:33:50 PST 2024
Item removed: D
Wed Nov 27 12:33:53 PST 2024
Item removed: A
Wed Nov 27 12:33:54 PST 2024
Item removed: C
PS G:\CPSC 210\Project\ProjectStarter>
```

## Phase 4: Task 3
Some classes can be refactored and some methods can be extracted into new sub classes to maintain single responsibility and improve readibility.
- Right now the InventoryManager class has too many responsibilities (eg. adding, removing, viewing and modifying items, etc.). 
Therefore, each responsibility can be extracted into new classes that extend InventoryManager. For example, a sub class named ItemAdder could contain 
the method for adding an item to the inventory. Similarly, there could be ItemRemover, ItemEditor, InventoryViewer, DataSaver and DataLoader classes 
that only contain single responsibility. 
- The ViewInventoryTab also holds mroe than one responsibility, such as displaying the inventory, removing items, highlighting low-stock items and saving/loading data. HighlightItems, RemoveItems, SaveData and LoadData classes can be extracted and added to the ui package to handle the corresponding functions.           