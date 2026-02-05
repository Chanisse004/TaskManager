public class TaskMain {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        try {
            manager.addTask("Do homework");
            manager.addTask("Go shopping");
            manager.addTask("Prepare presentation");
            manager.addTask("");
        } catch (InvalidTaskException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Task input finished.\n");
        }

        manager.displayTasks();
        manager.sortTasks();
        manager.displayTasks();

        manager.searchTask("Go shopping");
        manager.searchTask("Sleep");

        manager.removeTask("Do homework");
        manager.displayTasks();

        System.out.println("Longest task: " + manager.findLongestTask());

        System.out.println("Task at index 1: " + manager.getTaskByIndex(1));
        System.out.println("Task at index 5: " + manager.getTaskByIndex(5));
    }
}

