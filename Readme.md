💸 JavaFX Expense Tracker App

A simple and intuitive desktop application built using JavaFX that helps users track their daily expenses. The app allows users to add, view, categorize, and delete expenses, while providing a visual breakdown using a Pie Chart. Ideal for personal budgeting and finance management.

🧰 Features

✅ Add New Expenses with name, amount (₹), and category

🗑️ Delete Existing Expenses from the table

📊 Visual Summary with Pie Chart categorized by:

Food

Transport

Entertainment

Others

💵 Live Total Expense Calculation

🧮 Real-time updates of table, total, and pie chart

✨ Clean and user-friendly UI with JavaFX controls

📸 UI Preview

(Add screenshots here if possible — e.g., table view, form fields, pie chart)

🛠️ Technologies Used

Java 11+

JavaFX SDK

FXML (optional if modularized)

Maven/Gradle (optional for managing dependencies)

🚀 Getting Started
Prerequisites

Java Development Kit (JDK) 11 or higher

JavaFX SDK (if not using a modular JDK)

IDE such as IntelliJ IDEA, Eclipse, or VSCode

Setup Instructions

Clone the repository

git clone https://github.com/your-username/ExpenseTrackerApp.git
cd ExpenseTrackerApp


Set up JavaFX
Add the JavaFX SDK to your project libraries and VM options.

Example VM options (for running the app):

--module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml


Run the App

Run ExpenseTrackerApp.java from your IDE or terminal.

The app window should open showing the input form, table, and pie chart.

📂 Project Structure
ExpenseTrackerApp/
├── src/
│   └── ExpenseTrackerApp.java     # Main application file
├── README.md                      # Project description
└── ...                            # Any other resources

🔐 How It Works

Expenses are stored in an in-memory ObservableList<Expense>.

Each expense includes:

Name (String)

Amount (double, formatted to ₹)

Category (String)

Data is displayed in a TableView.

A PieChart displays total spending per category.

All views update dynamically on changes.

🧪 Sample Data
Expense Name	Amount (₹)	Category
Groceries	1500.00	Food
Metro Pass	400.00	Transport
Movie Night	300.00	Entertainment
💡 Future Improvements

Persistent storage (e.g., save/load to JSON or database)

Export expenses to CSV

Monthly report generation

Enhanced UI/UX with custom styling

Filtering/sorting by category/date
