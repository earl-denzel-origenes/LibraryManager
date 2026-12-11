LibraryManager
Earl Denzel Origenes-G7

Description:

Features
1. Add, edit, delete, search, and clear search results for books and magazines in a table view.
2. Borrow and return items while tracking borrower names and availability status.
3. Validate inputs (such as required fields and numeric years) and show clear alerts for invalid entries or missing selections.
4. Save and load records from a CSV file through the `File` menu, exit from the menu bar, and sort rows by clicking column headers.

How to Run
1. Open the project folder in IntelliJ IDEA and make sure a JDK is selected in the project settings.
2. Run `LibraryConsoleTest` first if you want to check the console output for the `Library` methods.
3. Run `MainFrame` to open the desktop window and use the interface.

Reflections:
Building the library app let me link object oriented ideas to an actual Java Swing screen. I started with the main classes but figuring out where checks for valid data should go took some trial and error.
The table part gave the most trouble. When sorting or filtering rows the selected index would not line up with the right item underneath so I had to map back to the item ID and reload the model each time.
Invalid entries like empty boxes or bad years also needed messages otherwise the buttons for edit or borrow would just fail.I think separating the data handling from the interface code helped a lot even if it felt extra at first.
Testing the Library class in the console caught problems before the GUI was added and the CSV load and save with exceptions showed how to keep records between runs.
Using Git commits in IntelliJ kept things from getting messy at the end.Encapsulation meant keeping fields private with rules inside the methods.
Book and Magazine could share from LibraryItem through inheritance and polymorphism let the library treat different items the same way.
Abstraction set up the basic contracts. Edge cases still needed watching though and not everything felt fully settled by the last version.
