import javafx.application.Application; 
import javafx.collections.FXCollections; 
import javafx.collections.ObservableList; 
import javafx.scene.Scene; 
import javafx.scene.chart.PieChart; 
import javafx.scene.control.*; 
import javafx.scene.layout.GridPane; 
import javafx.scene.layout.HBox; 
import javafx.scene.layout.VBox; 
import javafx.stage.Stage;  
public class ExpenseTrackerApp extends Application { 
    private final ObservableList<Expense> expenses = 
FXCollections.observableArrayList(); 
    private final PieChart pieChart = new PieChart();  
    @Override 
    public void start(Stage primaryStage) { 
        TextField expenseNameField = new TextField(); 
        expenseNameField.setPromptText("Enter expense name");  
        TextField amountField = new TextField(); 
        amountField.setPromptText("Enter amount in ₹"); 
        ComboBox<String> categoryComboBox = new ComboBox<>(); 
        categoryComboBox.setItems(FXCollections.observableArrayList("Food", 
"Transport", "Entertainment", "Others")); 
        categoryComboBox.setValue("Food"); 
        Button addButton = new Button("Add Expense"); 
        Button deleteButton = new Button("Delete Expense"); 
        TableView<Expense> tableView = new TableView<>(); 
        tableView.setItems(expenses); 
        TableColumn<Expense, String> nameColumn = new TableColumn<>("Expense 
Name"); 
        nameColumn.setCellValueFactory(cellData -> 
cellData.getValue().expenseNameProperty()); 
        TableColumn<Expense, String> amountColumn = new 
TableColumn<>("Amount"); 
        amountColumn.setCellValueFactory(cellData -> 
cellData.getValue().amountProperty());  
        TableColumn<Expense, String> categoryColumn = new 
TableColumn<>("Category"); 
        categoryColumn.setCellValueFactory(cellData -> 
cellData.getValue().categoryProperty()); 
        tableView.getColumns().addAll(nameColumn, amountColumn, 
categoryColumn); 
        Label totalExpenseLabel = new Label("Total Expense: ₹0.00"); 
        addButton.setOnAction(e -> { 
            String name = expenseNameField.getText(); 
            String amountText = amountField.getText(); 
            String category = categoryComboBox.getValue(); 
            if (name.isEmpty() || amountText.isEmpty()) { 
                showAlert("Invalid Input", "Please provide both name and 
amount."); 
                return; 
            } 
 
            try { 
                double amount = Double.parseDouble(amountText); 
                expenses.add(new Expense(name, amount, category)); 
                expenseNameField.clear(); 
                amountField.clear(); 
                updateTotalExpense(totalExpenseLabel); 
                updatePieChart(); 
            } catch (NumberFormatException ex) { 
                showAlert("Invalid Amount", "Please enter a valid number for 
amount."); 
            } 
        }); 
 
        // Delete Expense button action 
        deleteButton.setOnAction(e -> { 
            Expense selectedExpense = 
tableView.getSelectionModel().getSelectedItem(); 
            if (selectedExpense != null) { 
                expenses.remove(selectedExpense); 
                updateTotalExpense(totalExpenseLabel); 
                updatePieChart(); 
            } else { 
                showAlert("No Selection", "Please select an expense to 
delete."); 
            } 
        }); 
 
        // Layout for adding and deleting expenses 
        GridPane inputGrid = new GridPane(); 
        inputGrid.setHgap(10); 
        inputGrid.setVgap(10); 
        inputGrid.add(new Label("Expense Name:"), 0, 0); 
        inputGrid.add(expenseNameField, 1, 0); 
        inputGrid.add(new Label("Amount (₹):"), 0, 1); 
        inputGrid.add(amountField, 1, 1); 
        inputGrid.add(new Label("Category:"), 0, 2); 
        inputGrid.add(categoryComboBox, 1, 2); 
        inputGrid.add(addButton, 1, 3); 
        inputGrid.add(deleteButton, 1, 4); 
 
        // Layout for the whole scene 
        VBox layout = new VBox(10); 
        layout.getChildren().addAll(inputGrid, tableView, totalExpenseLabel); 
 
        // HBox to contain the layout and pie chart side by side 
        HBox mainLayout = new HBox(20); 
        mainLayout.getChildren().addAll(layout, pieChart); 
 
        // Scene and stage setup 
        Scene scene = new Scene(mainLayout, 700, 400); 
        primaryStage.setTitle("Expense Tracker"); 
        primaryStage.setScene(scene); 
        primaryStage.show(); 
    } 
 
    private void showAlert(String title, String message) { 
        Alert alert = new Alert(Alert.AlertType.WARNING); 
        alert.setTitle(title); 
        alert.setContentText(message); 
        alert.showAndWait(); 
    } 
 
    private void updateTotalExpense(Label totalExpenseLabel) { 
        double total = expenses.stream().mapToDouble(expense -> 
Double.parseDouble(expense.amountProperty().get())) 
                .sum(); 
        totalExpenseLabel.setText(String.format("Total Expense: ₹%.2f", 
total)); 
    } 
 
    private void updatePieChart() { 
        pieChart.getData().clear(); 
 
        ObservableList<PieChart.Data> pieChartData = 
FXCollections.observableArrayList(); 
        expenses.stream() 
                .collect(java.util.stream.Collectors.groupingBy(Expense::getCa
 tegory, 
                        java.util.stream.Collectors 
                                .summingDouble(expense -> 
Double.parseDouble(expense.amountProperty().get())))) 
                .forEach((category, total) -> { 
                    pieChartData.add(new PieChart.Data(category + ": ₹" + 
String.format("%.2f", total), total)); 
                }); 
 
        pieChart.setData(pieChartData); 
    } 
 
    public static void main(String[] args) { 
        launch(args); 
    } 
 
    public static class Expense { 
        private final javafx.beans.property.SimpleStringProperty expenseName; 
        private final javafx.beans.property.SimpleStringProperty amount; 
        private final javafx.beans.property.SimpleStringProperty category; 
 
        public Expense(String expenseName, double amount, String category) { 
            this.expenseName = new 
javafx.beans.property.SimpleStringProperty(expenseName); 
            this.amount = new 
javafx.beans.property.SimpleStringProperty(String.format("%.2f", amount)); 
            this.category = new 
javafx.beans.property.SimpleStringProperty(category); 
        } 
 
        public javafx.beans.property.SimpleStringProperty 
expenseNameProperty() { 
            return expenseName; 
        } 
 
        public javafx.beans.property.SimpleStringProperty amountProperty() { 
return amount; 
} 
public javafx.beans.property.SimpleStringProperty categoryProperty() { 
return category; 
} 
public String getCategory() { 
return category.get(); 
} 
} 
} 
