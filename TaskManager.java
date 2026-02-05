import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskManager {

    private List<String> tasks = new ArrayList<>();


    public void addTask(String task) throws InvalidTaskException {
        if (task == null || task.trim().isEmpty()) {
            throw new InvalidTaskException("Task cannot be empty!");
        }
        tasks.add(task);
        System.out.println("Added task: " + task);
    }


    public void removeTask(String task) {
        if (tasks.remove(task)) {
            System.out.println("Removed task: " + task);
        } else {
            System.out.println("Task not found: " + task);
        }
    }


    public int searchTask(String task) {
        int index = tasks.indexOf(task);
        if (index >= 0) {
            System.out.println("Task found at index: " + index);
        } else {
            System.out.println("Task not found.");
        }
        return index;
    }


    public void sortTasks() {
        Collections.sort(tasks);
        System.out.println("Tasks sorted.");
    }


    public String findLongestTask() {
        if (tasks.isEmpty()) return "No tasks available.";
        String longest = tasks.get(0);
        for (String t : tasks) {
            if (t.length() > longest.length()) longest = t;
        }
        return longest;
    }


    public String getTaskByIndex(int index) {
        try {
            return tasks.get(index);
        } catch (IndexOutOfBoundsException e) {
            return "Invalid index: " + index;
        }
    }


    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to show.");
        } else {
            System.out.println("Tasks:");
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(i + ": " + tasks.get(i));
            }
        }
    }
}
