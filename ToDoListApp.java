
import javax.swing.*;
        import java.awt.*;
        import java.awt.event.*;
        import java.io.*;
        import java.util.*;

public class ToDoListApp {
    private JFrame frame;
    private DefaultListModel<String> taskListModel;
    private JList<String> taskList;
    private JTextField taskField;

    private final String FILE_NAME = "tasks.txt";

    public ToDoListApp() {
        // --- Main Frame ---
        frame = new JFrame("To-Do List Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout(10, 10));

        // --- Title Label ---
        JLabel titleLabel = new JLabel("My To-Do List", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        frame.add(titleLabel, BorderLayout.NORTH);

        // --- Task Input Panel ---
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        taskField = new JTextField();
        JButton addButton = new JButton("Add Task");
        inputPanel.add(taskField, BorderLayout.CENTER);
        inputPanel.add(addButton, BorderLayout.EAST);

        frame.add(inputPanel, BorderLayout.SOUTH);

        // --- Task List ---
        taskListModel = new DefaultListModel<>();
        taskList = new JList<>(taskListModel);
        taskList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);

        frame.add(scrollPane, BorderLayout.CENTER);

        // --- Buttons Panel ---
        JPanel buttonPanel = new JPanel();
        JButton deleteButton = new JButton("Delete Task");
        JButton doneButton = new JButton("Mark as Done");
        JButton saveButton = new JButton("Save Tasks");
        JButton loadButton = new JButton("Load Tasks");

        buttonPanel.add(doneButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        frame.add(buttonPanel, BorderLayout.NORTH);

        // --- Button Actions ---
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteTask());
        doneButton.addActionListener(e -> markAsDone());
        saveButton.addActionListener(e -> saveTasks());
        loadButton.addActionListener(e -> loadTasks());

        // --- Enter Key Shortcut ---
        taskField.addActionListener(e -> addTask());

        // Load tasks automatically on startup
        loadTasks();

        frame.setVisible(true);
    }

    private void addTask() {
        String task = taskField.getText().trim();
        if (!task.isEmpty()) {
            taskListModel.addElement("☐ " + task);
            taskField.setText("");
        } else {
            JOptionPane.showMessageDialog(frame, "Please enter a task first.");
        }
    }

    private void deleteTask() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            taskListModel.remove(index);
        } else {
            JOptionPane.showMessageDialog(frame, "Select a task to delete.");
        }
    }

    private void markAsDone() {
        int index = taskList.getSelectedIndex();
        if (index != -1) {
            String task = taskListModel.getElementAt(index);
            if (task.startsWith("☐")) {
                taskListModel.set(index, task.replace("☐", "☑"));
            } else {
                taskListModel.set(index, task.replace("☑", "☐"));
            }
        } else {
            JOptionPane.showMessageDialog(frame, "Select a task to mark as done.");
        }
    }

    private void saveTasks() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < taskListModel.size(); i++) {
                writer.write(taskListModel.getElementAt(i));
                writer.newLine();
            }
            JOptionPane.showMessageDialog(frame, "Tasks saved successfully!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, "Error saving tasks: " + e.getMessage());
        }
    }

    private void loadTasks() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                taskListModel.clear();
                String line;
                while ((line = reader.readLine()) != null) {
                    taskListModel.addElement(line);
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(frame, "Error loading tasks: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoListApp::new);
    }
}
