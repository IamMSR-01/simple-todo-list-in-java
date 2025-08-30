import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;


public class TodoList {
    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    // add task 
    public void addTask(String title){
        int id = tasks.size() + 1;
        tasks.add(new Task(id, title));
        System.out.println("Task Added Successfully");
    }

    // view task
    public void viewTasks(){
        if (tasks.isEmpty()) {
            System.out.println("No task available");
            return;
        }
        for(Task t : tasks){
            String status = t.getIsCompleted() ? "Done" : "Pending";

            System.out.println("[" + t.getId() + "]" + t.getTitle() + " _ " + status);
        }
    }

    // mark done
    public void markTaskDone(int id){
        for(Task t : tasks){
            if (t.getId() == id)  {
                t.markDone();
                System.out.println("Task marked done");
                return;
            }
        }
        System.out.println("Task not found");
    }

    // Delete task
    public void deleteTask(int id){
        Iterator<Task> it = tasks.iterator();

        while(it.hasNext()){
            Task t = it.next();
            if (t.getId() == id) {
                it.remove();
                System.out.println("Task Delete!");
                return;
            }
        }
        System.out.println("Task not found");
    }

    // save tasks into file
    public void saveToFile(){
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for(Task t : tasks){
                pw.println(t.getId() + "," + t.getTitle() + "," + t.getIsCompleted());
            }
        } catch (Exception e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // Load from file
    public void loadFromFile(){
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            while((line = br.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                boolean done = Boolean.parseBoolean(parts[2]);

                Task t = new Task(id, title);

                if(done) t.markDone();

                tasks.add(t);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File does not exist");
        }catch (IOException e){
            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }


}
