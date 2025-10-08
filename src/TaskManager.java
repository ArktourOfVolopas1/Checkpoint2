import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks;
    private static int taskCount = 0;

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    //Метод для добавления обычной задачи
    public void addTask(Task task) {
        tasks.add(task);
        taskCount++;
    }

    //Метод для добавления задачи с дедлайном
    public void addDeadlineTask(String title, String description,
                                LocalDate creationDate, LocalDate deadline) {
        DeadlineTask task = new DeadlineTask(title, description, creationDate, deadline);
        tasks.add(task);
        taskCount++;
    }

    //Метод для добавления повторяющейся задачи
    public void addRecurringTask(String title, String description,
                                 LocalDate creationDate, String repeatInterval,
                                 LocalDate startDate) {
        RecurringTask task = new RecurringTask(title, description, creationDate,
                repeatInterval, startDate);
        tasks.add(task);
        taskCount++;
    }

    //Метод для удаления задачи по индексу
    public boolean removeTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            taskCount--;
            return true;
        }
        return false;
    }

    //Метод для просмотра всех задач
    public void displayAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        System.out.println("Все задачи");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println("Задача номер " + (i + 1));
            System.out.println(tasks.get(i));
        }
    }

    //сортировка вставками


    public void displayTasksSortedByCreationDate() {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        //1) Создать копию списка для сортировки
        List<Task> sortedTasks = new ArrayList<>(tasks);

        // Ручная сортировка вставками по дате создания
        for (int i = 1; i < sortedTasks.size(); i++) {
            Task currentTask = sortedTasks.get(i);
            LocalDate currentDate = currentTask.getCreationDate();
            int j = i - 1;

            //Сдвигаем элементы, которые больше текущего
            while (j >= 0 && sortedTasks.get(j).getCreationDate().compareTo(currentDate) > 0) {
                sortedTasks.set(j + 1, sortedTasks.get(j));
                j--;
            }

            //Вставляем текущий элемент на правильную позицию
            sortedTasks.set(j + 1, currentTask);
        }

        //Вывод отсортированного списка
        System.out.println("Задачи, которые отсортированные");
        for (int i = 0; i < sortedTasks.size(); i++) {
            System.out.println("Задача номер " + (i + 1));
            System.out.println(sortedTasks.get(i));
        }
    }

    //Статический метод для получения количества созданных задач
    public static int getTaskCount() {
        return taskCount;
    }

    //Геттер для списка задач (инкапсуляция)
    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public int getTasksSize() {
        return tasks.size();
    }
}