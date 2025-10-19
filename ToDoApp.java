import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
public class ToDoApp 
{
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;
    private JTextField taskField;
    private JComboBox<String> priorityBox;
    private ArrayList<Task> tasks;
    private final String FILE_NAME = "tasks.dat";
    public ToDoApp() 
    {
        tasks = new ArrayList<>();
        loadTasks();
        frame = new JFrame("To-Do List Application");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel();
        taskField = new JTextField(15);
        String[] priorities = {"High", "Medium", "Low"};
        priorityBox = new JComboBox<>(priorities);
        JButton addButton = new JButton("Add Task");

        inputPanel.add(new JLabel("Task:"));
        inputPanel.add(taskField);
        inputPanel.add(new JLabel("Priority:"));
        inputPanel.add(priorityBox);
        inputPanel.add(addButton);
        frame.add(inputPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"Task", "Priority"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton updateButton = new JButton("Update Task");
        JButton deleteButton = new JButton("Delete Task");
        JButton saveButton = new JButton("Save Tasks");
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(saveButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Load tasks into table
        refreshTable();

        // Actions
        addButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                addTask();
            }
        });

        updateButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                updateTask();
            }
        });

        deleteButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                deleteTask();
            }
        });

        saveButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                saveTasks();
            }
        });

        frame.setVisible(true);
    }

    private void addTask() 
    {
        String name = taskField.getText();
        String priority = (String) priorityBox.getSelectedItem();
        if (!name.isEmpty()) 
        {
            Task task = new Task(name, priority);
            tasks.add(task);
            model.addRow(new Object[]{name, priority});
            taskField.setText("");
        }
    }

    private void updateTask() 
    {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) 
        {
            String name = taskField.getText();
            String priority = (String) priorityBox.getSelectedItem();
            tasks.get(selectedRow).setName(name);
            tasks.get(selectedRow).setPriority(priority);
            refreshTable();
        } 
        else 
        {
            JOptionPane.showMessageDialog(frame, "Select a task to update");
        }
    }

    private void deleteTask() 
    {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) 
        {
            tasks.remove(selectedRow);
            refreshTable();
        } 
        else 
        {
            JOptionPane.showMessageDialog(frame, "Select a task to delete");
        }
    }

    private void refreshTable() 
    {
        model.setRowCount(0);
        for (Task t : tasks)   
        {
            model.addRow(new Object[]{t.getName(), t.getPriority()});
        }
    }

    private void saveTasks() 
    {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) 
        {
            oos.writeObject(tasks);
            JOptionPane.showMessageDialog(frame, "Tasks saved successfully!");
        } 
        catch (IOException e) 
        {
            JOptionPane.showMessageDialog(frame, "Error saving tasks: " + e.getMessage());
        }
    }

    private void loadTasks() 
    {
        File file = new File(FILE_NAME);
        if (file.exists()) 
        {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) 
            {
                Object obj = ois.readObject();
                if (obj instanceof ArrayList) 
                {
                    ArrayList<?> raw = (ArrayList<?>) obj;
                    ArrayList<Task> loaded = new ArrayList<>();
                    for (Object o : raw) 
                    {
                        if (o instanceof Task) 
                        {
                            loaded.add((Task) o);
                        }
                    }
                    tasks = loaded;
                } 
                else 
                {
                    tasks = new ArrayList<>();
                }
            } 
            catch (IOException | ClassNotFoundException e) 
            {
                tasks = new ArrayList<>();
            }
        }
    }

    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(ToDoApp::new);
    }
}