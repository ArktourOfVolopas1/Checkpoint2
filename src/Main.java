import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //Создаем менеджер задач
        TaskManager taskManager = new TaskManager();

        System.out.println("Менеджер задач (Демонстрация)\n");

        //Создаем задачи в разном порядке (не по дате создания)
        System.out.println("1) Создание задач:");

        //Обычные задачи
        Task task1 = new Task("Изучить Java", "Изучить основы ООП", LocalDate.of(2025, 10, 20));
        Task task2 = new Task("Подготовиться к экзамену", "Выполнить задание по JavaScript", LocalDate.of(2025, 10, 18));

        //Задача с дедлайном
        DeadlineTask deadlineTask = new DeadlineTask("Сдать проект",
                "Завершить работу над проектом",
                LocalDate.of(2025, 11, 5),
                LocalDate.of(2025, 12, 1));

        //Повторяющаяся задача
        RecurringTask recurringTask = new RecurringTask("Утренняя зарядка",
                "Ежедневные упражнения",
                LocalDate.of(2025, 10, 15),
                "ежедневно",
                LocalDate.of(2025, 10, 16));

        //Добавить задание в менеджер
        taskManager.addTask(task1);
        taskManager.addTask(task2);
        taskManager.addTask(deadlineTask);
        taskManager.addTask(recurringTask);

        //Добавить еще задачи через методы менеджера
        taskManager.addDeadlineTask("Сдать экзамен в автошколе",
                "Оплатить кредит",
                LocalDate.of(2025, 10, 25),
                LocalDate.of(2025, 10, 31));

        System.out.println("Создано задач: " + TaskManager.getTaskCount());

        //Демонстрация геттеров и сеттеров
        System.out.println("\n2) Демонстрация геттеров и сеттеров: ");
        System.out.println("Название первой задачи: " + task1.getTitle());
        System.out.println("Дедлайн: " + deadlineTask.getDeadline());
        System.out.println("Интервал повторения: " + recurringTask.getRepeatInterval());

        //Использование сеттеров
        task1.setTitle("Изучить Java ООП");
        deadlineTask.setDeadline(LocalDate.of(2025, 10, 27));
        recurringTask.setRepeatInterval("еженедельно");

        System.out.println("\nПосле изменения через сеттеры:");
        System.out.println("Новое название: " + task1.getTitle());
        System.out.println("Новый дедлайн: " + deadlineTask.getDeadline());
        System.out.println("Новый интервал: " + recurringTask.getRepeatInterval());

        //Просмотр всех задач (без сортировки)
        System.out.println("\n3) Все задачи (без сортировки):");
        taskManager.displayAllTasks();

        //Просмотр задач с ручной сортировкой по дате создания
        System.out.println("\n4) Сортировка вставкой (просмотр задач с сортировкой):");
        taskManager.displayTasksSortedByCreationDate();

        //удаление задачи
        System.out.println("\n5) Удаление задач:");
        System.out.println("Количество задач до удаления: " + taskManager.getTasksSize());

        if (taskManager.removeTask(0)) {
            System.out.println("Первая задача удалена успешно!");
        }

        System.out.println("Количество задач после удаления: " + taskManager.getTasksSize());
        System.out.println("Общее количество созданных задач: " + TaskManager.getTaskCount());

        //Финальный просмотр отсортированных задач
        System.out.println("\n6) Финальный отсортированный список задач: ");
        taskManager.displayTasksSortedByCreationDate();
    }
}