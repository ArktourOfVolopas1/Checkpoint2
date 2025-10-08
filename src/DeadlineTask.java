//Класс Задача с дедлайном

import java.time.LocalDate;

public class DeadlineTask extends Task {
    private LocalDate deadline;

    DeadlineTask(String title, String description, LocalDate creationDate, LocalDate deadline) {
        super(title, description, creationDate);
        setDescription(description);
        setTitle(title);
        setCreationDate(creationDate);
        this.deadline = this.deadline;
    }

    //Геттер
    public LocalDate getDeadline() {
        return deadline;
    }

    //Сеттер
    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    @Override
    public String toString() {
        return super.toString() + "\nДедлайн: " + deadline;
    }
}