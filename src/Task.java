//(базовое) задание| Задача
import java.time.LocalDate;

public class Task {
    private String title;
    private String description;
    private LocalDate creationDate;

    // Конструктор
    Task(String title, String description, LocalDate creationDate) {
        this.title = title;
        this.description = description;
        this.creationDate = creationDate;
    }

    // Геттеры
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    // Сеттеры
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public String toString() {
        return "Задача: " + title +
                "\nОписание: " + description +
                "\nДата создания: " + creationDate;
    }
}