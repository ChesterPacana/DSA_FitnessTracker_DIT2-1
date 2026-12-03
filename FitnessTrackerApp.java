import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.sql.*;

public class FitnessTrackerApp extends JFrame implements ActionListener {
    private JLabel lblHeader, lblDate, lblDateHint, lblFind, lblGoalSection, lblGoalName, lblGoalType, lblGoalTarget, lblWorkoutSection, lblWorkoutName, lblCaloriesBurned, lblMealSection, lblMealName, lblMealCalories;
    private JTextField txtDate, txtFind, txtGoalName, txtGoalTarget, txtWorkoutName, txtCaloriesBurned, txtMealName, txtMealCalories;
    private JComboBox<String> cmbGoalType, cmbView;
    private JButton btnClear, btnConfirmGoal, btnConfirmWorkout, btnConfirmMeal, btnSearch, btnFindWorkout, btnFindMeal, btnDeleteWorkout, btnDeleteMeal, btnDeleteGoal;
    private JTextArea txaProgressReport;
    private JScrollPane scrollReport;
    private static final String[] goalTypes = {
        "Calories Burned", "Calorie Limit"
    };
    private static final String[] viewTypes = {
        "All Workouts", "All Meals", "All Goals", "Overall Progress"
    };
    private int totalWorkouts, totalBurned, totalMeals, totalEaten, dayBurned, dayEaten;
    private int userId;
    private String username;

    FitnessTrackerApp(int userId, String username) {
        this.userId = userId;
        this.username = username;

        setTitle("Fitness Tracker Application");
        setSize(1000, 590);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblHeader = new JLabel("FITNESS TRACKER  -  " + username, SwingConstants.CENTER);
        lblHeader.setBounds(0, 10, 1000, 35);
        add(lblHeader);

        lblDate = new JLabel("Date:");
        lblDate.setBounds(30, 95, 120, 25);
        add(lblDate);

        txtDate = new JTextField();
        txtDate.setBounds(150, 95, 190, 25);
        add(txtDate);

        lblDateHint = new JLabel("format: yyyy-mm-dd");
        lblDateHint.setBounds(150, 119, 190, 18);
        add(lblDateHint);

        lblGoalSection = new JLabel("FITNESS GOALS");
        lblGoalSection.setBounds(30, 140, 250, 25);
        add(lblGoalSection);

        lblGoalName = new JLabel("Goal Name:");
        lblGoalName.setBounds(30, 175, 120, 25);
        add(lblGoalName);

        txtGoalName = new JTextField();
        txtGoalName.setBounds(150, 175, 190, 25);
        add(txtGoalName);

        lblGoalType = new JLabel("Goal Type:");
        lblGoalType.setBounds(30, 210, 120, 25);
        add(lblGoalType);

        cmbGoalType = new JComboBox<>(goalTypes);
        cmbGoalType.setBounds(150, 210, 190, 25);
        add(cmbGoalType);

        lblGoalTarget = new JLabel("Target (per day):");
        lblGoalTarget.setBounds(30, 245, 120, 25);
        add(lblGoalTarget);

        txtGoalTarget = new JTextField();
        txtGoalTarget.setBounds(150, 245, 190, 25);
        add(txtGoalTarget);

        lblWorkoutSection = new JLabel("WORKOUT RECORD");
        lblWorkoutSection.setBounds(30, 295, 250, 25);
        add(lblWorkoutSection);

        lblWorkoutName = new JLabel("Workout Name:");
        lblWorkoutName.setBounds(30, 330, 120, 25);
        add(lblWorkoutName);

        txtWorkoutName = new JTextField();
        txtWorkoutName.setBounds(150, 330, 190, 25);
        add(txtWorkoutName);

        lblCaloriesBurned = new JLabel("Calories Burned:");
        lblCaloriesBurned.setBounds(30, 365, 120, 25);
        add(lblCaloriesBurned);

        txtCaloriesBurned = new JTextField();
        txtCaloriesBurned.setBounds(150, 365, 190, 25);
        add(txtCaloriesBurned);

        lblMealSection = new JLabel("MEAL RECORD");
        lblMealSection.setBounds(30, 415, 250, 25);
        add(lblMealSection);

        lblMealName = new JLabel("Meal Name:");
        lblMealName.setBounds(30, 450, 120, 25);
        add(lblMealName);

        txtMealName = new JTextField();
        txtMealName.setBounds(150, 450, 190, 25);
        add(txtMealName);

        lblMealCalories = new JLabel("Calories:");
        lblMealCalories.setBounds(30, 485, 120, 25);
        add(lblMealCalories);

        txtMealCalories = new JTextField();
        txtMealCalories.setBounds(150, 485, 190, 25);
        add(txtMealCalories);

        btnClear = new JButton("Clear");
        btnClear.setBounds(360, 95, 150, 30);
        add(btnClear);

        btnConfirmGoal = new JButton("Confirm Goal");
        btnConfirmGoal.setBounds(360, 210, 150, 30);
        add(btnConfirmGoal);

        btnConfirmWorkout = new JButton("Confirm Workout");
        btnConfirmWorkout.setBounds(360, 347, 150, 30);
        add(btnConfirmWorkout);

        btnConfirmMeal = new JButton("Confirm Meal");
        btnConfirmMeal.setBounds(360, 467, 150, 30);
        add(btnConfirmMeal);

        cmbView = new JComboBox<>(viewTypes);
        cmbView.setBounds(530, 95, 260, 25);
        add(cmbView);

        btnSearch = new JButton("Search");
        btnSearch.setBounds(805, 93, 120, 30);
        add(btnSearch);

        lblFind = new JLabel("Enter ID:");
        lblFind.setBounds(530, 130, 80, 25);
        add(lblFind);

        txtFind = new JTextField();
        txtFind.setBounds(615, 130, 80, 25);
        add(txtFind);

        btnFindWorkout = new JButton("Find Workout");
        btnFindWorkout.setBounds(705, 128, 120, 30);
        add(btnFindWorkout);

        btnFindMeal = new JButton("Find Meal");
        btnFindMeal.setBounds(830, 128, 95, 30);
        add(btnFindMeal);

        btnDeleteWorkout = new JButton("Delete Workout");
        btnDeleteWorkout.setBounds(530, 165, 125, 30);
        add(btnDeleteWorkout);

        btnDeleteMeal = new JButton("Delete Meal");
        btnDeleteMeal.setBounds(665, 165, 125, 30);
        add(btnDeleteMeal);

        btnDeleteGoal = new JButton("Delete Goal");
        btnDeleteGoal.setBounds(800, 165, 125, 30);
        add(btnDeleteGoal);

        txaProgressReport = new JTextArea();
        txaProgressReport.setEditable(false);
        txaProgressReport.setLineWrap(true);
        txaProgressReport.setWrapStyleWord(true);

        scrollReport = new JScrollPane(txaProgressReport);
        scrollReport.setBounds(530, 205, 410, 305);
        add(scrollReport);

        btnClear.addActionListener(this);
        btnConfirmGoal.addActionListener(this);
        btnConfirmWorkout.addActionListener(this);
        btnConfirmMeal.addActionListener(this);
        btnSearch.addActionListener(this);
        btnFindWorkout.addActionListener(this);
        btnFindMeal.addActionListener(this);
        btnDeleteWorkout.addActionListener(this);
        btnDeleteMeal.addActionListener(this);
        btnDeleteGoal.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnClear) {
        txtFind.setText("");
        txtGoalName.setText("");
        txtGoalTarget.setText("");
        cmbGoalType.setSelectedIndex(0);
        txtWorkoutName.setText("");
        txtCaloriesBurned.setText("");
        txtMealName.setText("");
        txtMealCalories.setText("");
            txtDate.setText("");
        } else if (e.getSource() == btnConfirmGoal) {
            String goalName = txtGoalName.getText().trim();
        String targetText = txtGoalTarget.getText().trim();
        String goalType = (String) cmbGoalType.getSelectedItem();

        if (goalName.isEmpty() || targetText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both Goal Name and Target.");
            return;
        }

        double target;
        try {
            target = Double.parseDouble(targetText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Target must be a number.");
            return;
        }

        Date entryDate = readDate();
        if (entryDate == null) {
            return;
        }

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            PreparedStatement statement = connection.prepareStatement("INSERT INTO goals (user_id, goalName, goalType, targetValue) VALUES (?, ?, ?, ?)");
            statement.setInt(1, userId);
            statement.setString(2, goalName);
            statement.setString(3, goalType);
            statement.setDouble(4, target);
            statement.executeUpdate();
            statement.close();
            connection.close();
        } catch (SQLException ex) {
            dbError(ex);
            return;
        }
        JOptionPane.showMessageDialog(this, "Goal Saved: " + goalName);
        txtGoalName.setText("");
        txtGoalTarget.setText("");
        cmbGoalType.setSelectedIndex(0);
        checkGoals(entryDate);
        } else if (e.getSource() == btnConfirmWorkout) {
            String workoutName = txtWorkoutName.getText().trim();
        String burnedText = txtCaloriesBurned.getText().trim();

        if (workoutName.isEmpty() || burnedText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both Workout Name and Calories Burned.");
            return;
        }

        int caloriesBurned;
        try {
            caloriesBurned = Integer.parseInt(burnedText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Calories Burned must be a whole number.");
            return;
        }

        Date entryDate = readDate();
        if (entryDate == null) {
            return;
        }

        int newId;
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            PreparedStatement statement = connection.prepareStatement("INSERT INTO workouts (user_id, name, caloriesBurned, entryDate) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            statement.setInt(1, userId);
            statement.setString(2, workoutName);
            statement.setInt(3, caloriesBurned);
            statement.setDate(4, entryDate);
            statement.executeUpdate();
            newId = getNewId(statement);
            statement.close();
            connection.close();
        } catch (SQLException ex) {
            dbError(ex);
            return;
        }

        JOptionPane.showMessageDialog(this, "Workout Saved. Workout ID: " + newId);
        txtWorkoutName.setText("");
        txtCaloriesBurned.setText("");
        checkGoals(entryDate);
        } else if (e.getSource() == btnConfirmMeal) {
            String mealName = txtMealName.getText().trim();
        String caloriesText = txtMealCalories.getText().trim();

        if (mealName.isEmpty() || caloriesText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in both Meal Name and Calories.");
            return;
        }

        int mealCalories;
        try {
            mealCalories = Integer.parseInt(caloriesText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Calories must be a whole number.");
            return;
        }

        Date entryDate = readDate();
        if (entryDate == null) {
            return;
        }

        int newId;
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            PreparedStatement statement = connection.prepareStatement("INSERT INTO meals (user_id, name, calories, entryDate) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            statement.setInt(1, userId);
            statement.setString(2, mealName);
            statement.setInt(3, mealCalories);
            statement.setDate(4, entryDate);
            statement.executeUpdate();
            newId = getNewId(statement);
            statement.close();
            connection.close();
        } catch (SQLException ex) {
            dbError(ex);
            return;
        }

        JOptionPane.showMessageDialog(this, "Meal Saved. Meal ID: " + newId);
        txtMealName.setText("");
        txtMealCalories.setText("");
        checkGoals(entryDate);
        } else if (e.getSource() == btnSearch) {
            int choice = cmbView.getSelectedIndex();

        Date day = null;
        if (choice >= 3) {
            day = readDate();
            if (day == null) {
                return;
            }
        }
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            String text = "";

            if (choice == 0) {
                text = listWorkouts(connection);
            } else if (choice == 1) {
                text = listMeals(connection);
            } else if (choice == 2) {
                text = listGoals(connection);
            } else {
                text = buildReport(connection, day);
            }

            connection.close();
            txaProgressReport.setText(text);
            txaProgressReport.setCaretPosition(0);
        } catch (SQLException ex) {
            dbError(ex);
        }
        } else if (e.getSource() == btnFindWorkout) {
            int id = readId("find");
        if (id == -1) {
            return;
        }

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            BinarySearchTree<Workout> tree = loadWorkoutTree(connection);
            connection.close();

            Workout found = tree.search(id);
            if (found == null) {
                txaProgressReport.setText("Workout #" + id + " was not found.");
            } else {
                txaProgressReport.setText("WORKOUT FOUND (binary search tree)\n"
                        + "ID: " + found.getWorkoutId() + "\n"
                        + "Name: " + found.getName() + "\n"
                        + "Calories Burned: " + found.getCaloriesBurned() + " kcal\n"
                        + "Found after " + tree.getSteps() + " step(s) in a tree of " + tree.size() + " workouts\n");
            }
            txaProgressReport.setCaretPosition(0);
        } catch (SQLException ex) {
            dbError(ex);
        };
        } else if (e.getSource() == btnFindMeal) {
            int id = readId("find");
        if (id == -1) {
            return;
        }

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            BinarySearchTree<Meal> tree = loadMealTree(connection);
            connection.close();

            Meal found = tree.search(id);
            if (found == null) {
                txaProgressReport.setText("Meal #" + id + " was not found.");
            } else {
                txaProgressReport.setText("MEAL FOUND (binary search tree)\n"
                        + "ID: " + found.getMealId() + "\n"
                        + "Name: " + found.getName() + "\n"
                        + "Calories: " + found.getCalories() + " kcal\n"
                        + "Found after " + tree.getSteps() + " step(s) in a tree of " + tree.size() + " meals\n");
            }
            txaProgressReport.setCaretPosition(0);
        } catch (SQLException ex) {
            dbError(ex);
        }
        } else if (e.getSource() == btnDeleteWorkout) {
            deleteRecord("workouts", "workoutId", "Workout");
        } else if (e.getSource() == btnDeleteMeal) {
            deleteRecord("meals", "mealId", "Meal");
        } else if (e.getSource() == btnDeleteGoal) {
            deleteRecord("goals", "id", "Goal");
        }
    }

    private Date readDate() {
        String dateText = txtDate.getText().trim();
        if (dateText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type the date (yyyy-mm-dd).");
            return null;
        }
        try {
            return Date.valueOf(dateText);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Date must be in the format yyyy-mm-dd (example: 2026-11-02).");
            return null;
        }
    }
    
    private int getNewId(PreparedStatement statement) throws SQLException {
        ResultSet keys = statement.getGeneratedKeys();
        int newId = 0;
        if (keys.next()) {
            newId = keys.getInt(1);
        }
        keys.close();
        return newId;
    }
    private void loadTotals(Connection connection, Date day) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*), COALESCE(SUM(caloriesBurned), 0) FROM workouts WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        RS.next();
        totalWorkouts = RS.getInt(1);
        totalBurned = RS.getInt(2);
        RS.close();
        statement.close();

        statement = connection.prepareStatement("SELECT COUNT(*), COALESCE(SUM(calories), 0) FROM meals WHERE user_id = ?");
        statement.setInt(1, userId);
        RS = statement.executeQuery();
        RS.next();
        totalMeals = RS.getInt(1);
        totalEaten = RS.getInt(2);
        RS.close();
        statement.close();

        statement = connection.prepareStatement("SELECT COALESCE(SUM(caloriesBurned), 0) FROM workouts WHERE user_id = ? AND entryDate = ?");
        statement.setInt(1, userId);
        statement.setDate(2, day);
        RS = statement.executeQuery();
        RS.next();
        dayBurned = RS.getInt(1);
        RS.close();
        statement.close();

        statement = connection.prepareStatement("SELECT COALESCE(SUM(calories), 0) FROM meals WHERE user_id = ? AND entryDate = ?");
        statement.setInt(1, userId);
        statement.setDate(2, day);
        RS = statement.executeQuery();
        RS.next();
        dayEaten = RS.getInt(1);
        RS.close();
        statement.close();
    }
    private int currentValueFor(String goalType) {
        if (goalType.equals("Calories Burned")) {
            return dayBurned;
        } else {
            return dayEaten;
        }
    }
    private void checkGoals(Date day) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            loadTotals(connection, day);

            PreparedStatement statement = connection.prepareStatement("SELECT goalName, goalType, targetValue FROM goals WHERE user_id = ?");
            statement.setInt(1, userId);
            ResultSet RS = statement.executeQuery();

            String notifications = "";
            while (RS.next()) {
                String goalName = RS.getString("goalName");
                String goalType = RS.getString("goalType");
                double target = RS.getDouble("targetValue");
                int current = currentValueFor(goalType);

                if (goalType.equals("Calorie Limit")) {
                    if (current > target) {
                        notifications += "Over your limit: " + goalName + " (" + current + " / " + (int) target + " kcal)\n";
                    } else if (current >= target * 0.9) {
                        notifications += "Close to your limit: " + goalName + " (" + current + " / " + (int) target + " kcal)\n";
                    }
                } else {
                    if (current >= target) {
                        notifications += "Goal reached: " + goalName + " (" + current + " / " + (int) target + " kcal)\n";
                    } else if (current >= target * 0.8) {
                        notifications += "Almost there: " + goalName + " (" + (int) (target - current) + " kcal to go)\n";
                    }
                }
            }
            RS.close();
            statement.close();
            connection.close();

            if (!notifications.isEmpty()) {
                JOptionPane.showMessageDialog(this, notifications, "Goal Notification", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            dbError(ex);
        }
    }
  
    private String listWorkouts(Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT workoutId, name, caloriesBurned, entryDate FROM workouts WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        String text = "WORKOUTS\n";
        boolean found = false;
        while (RS.next()) {
            found = true;
            text += "#" + RS.getInt("workoutId") + "  " + RS.getDate("entryDate") + "  "
                    + RS.getString("name") + "  -  " + RS.getInt("caloriesBurned") + " kcal burned\n";
        }
        if (!found) {
            text += "No workouts logged yet.\n";
        }
        RS.close();
        statement.close();
        return text;
    }

    private String listMeals(Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT mealId, name, calories, entryDate FROM meals WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        String text = "MEALS\n";
        boolean found = false;
        while (RS.next()) {
            found = true;
            text += "#" + RS.getInt("mealId") + "  " + RS.getDate("entryDate") + "  "
                    + RS.getString("name") + "  -  " + RS.getInt("calories") + " kcal\n";
        }
        if (!found) {
            text += "No meals logged yet.\n";
        }
        RS.close();
        statement.close();
        return text;
    }

    private String listGoals(Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("SELECT id, goalName, goalType, targetValue FROM goals WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        String text = "GOALS\n";
        boolean found = false;
        while (RS.next()) {
            found = true;
            text += "#" + RS.getInt("id") + "  " + RS.getString("goalName") + "  ("
                    + RS.getString("goalType") + ")  target: " + (int) RS.getDouble("targetValue") + " kcal per day\n";
        }
        if (!found) {
            text += "No goals set yet.\n";
        }
        RS.close();
        statement.close();
        return text;
    }
    private String buildReport(Connection connection, Date day) throws SQLException {
        loadTotals(connection, day);
        String report = "";

        report += "WORKOUT REPORT\n";
        report += "Total workouts: " + totalWorkouts + "\n";
        report += "Total calories burned: " + totalBurned + " kcal\n";
        if (totalWorkouts > 0) {
            report += "Average burn per workout: " + (totalBurned / totalWorkouts) + " kcal\n";
        }
        report += "Calories burned on " + day + ": " + dayBurned + " kcal\n";

        report += "\n";
        report += "MEAL REPORT\n";
        report += "Total meals: " + totalMeals + "\n";
        report += "Total calories consumed: " + totalEaten + " kcal\n";
        if (totalMeals > 0) {
            report += "Average calories per meal: " + (totalEaten / totalMeals) + " kcal\n";
        }
        report += "Calories consumed on " + day + ": " + dayEaten + " kcal\n";

        report += "\nNet calories on " + day + " (eaten - burned): " + (dayEaten - dayBurned) + " kcal\n";
        report += "\nFITNESS GOALS (" + day + ")\n";

        PreparedStatement statement = connection.prepareStatement("SELECT goalName, goalType, targetValue FROM goals WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        boolean hasGoals = false;
        while (RS.next()) {
            hasGoals = true;
            String goalType = RS.getString("goalType");
            double target = RS.getDouble("targetValue");
            int current = currentValueFor(goalType);
            int percent = 0;
            if (target > 0) {
                percent = (int) (current * 100 / target);
            }
            report += RS.getString("goalName") + " (" + goalType + "): "
                    + current + " / " + (int) target + " kcal  [" + percent + "%]\n";
        }
        if (!hasGoals) {
            report += "No goals set.\n";
        }
        RS.close();
        statement.close();
        return report;
    }

    private BinarySearchTree<Workout> loadWorkoutTree(Connection connection) throws SQLException {
        BinarySearchTree<Workout> tree = new BinarySearchTree<>();

        PreparedStatement statement = connection.prepareStatement("SELECT workoutId, name, caloriesBurned FROM workouts WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        while (RS.next()) {
            Workout workout = new Workout(RS.getInt("workoutId"), RS.getString("name"), RS.getInt("caloriesBurned"));
            tree.insert(workout.getWorkoutId(), workout);
        }
        RS.close();
        statement.close();
        return tree;
    }

    private BinarySearchTree<Meal> loadMealTree(Connection connection) throws SQLException {
        BinarySearchTree<Meal> tree = new BinarySearchTree<>();

        PreparedStatement statement = connection.prepareStatement("SELECT mealId, name, calories FROM meals WHERE user_id = ?");
        statement.setInt(1, userId);
        ResultSet RS = statement.executeQuery();
        while (RS.next()) {
            Meal meal = new Meal(RS.getInt("mealId"), RS.getString("name"), RS.getInt("calories"));
            tree.insert(meal.getMealId(), meal);
        }
        RS.close();
        statement.close();
        return tree;
    }

    private void deleteRecord(String table, String idColumn, String label) {
        int id = readId("delete");
        if (id == -1) {
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete " + label + " #" + id + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitness_tracker", "root", "");
            PreparedStatement statement = connection.prepareStatement("DELETE FROM " + table + " WHERE " + idColumn + " = ? AND user_id = ?");
            statement.setInt(1, id);
            statement.setInt(2, userId);
            int deleted = statement.executeUpdate();
            statement.close();
            connection.close();

            if (deleted > 0) {
                JOptionPane.showMessageDialog(this, label + " #" + id + " deleted.");
                txtFind.setText("");
                txaProgressReport.setText("");
            } else {
                JOptionPane.showMessageDialog(this, label + " #" + id + " was not found.");
            }
        } catch (SQLException ex) {
            dbError(ex);
        }
    }

    private int readId(String action) {
        String idText = txtFind.getText().trim();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an ID to " + action + ".");
            return -1;
        }
        try {
            int id = Integer.parseInt(idText);
            if (id < 1) {
                JOptionPane.showMessageDialog(this, "ID must be 1 or higher.");
                return -1;
            }
            return id;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID must be a whole number.");
            return -1;
        }
    }

    private void dbError(SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database connection error!");
    }
}
