//Класс повторяющиеся задание

import java.time.LocalDate;

public class RecurringTask extends Task {
    private String repeatInterval;
    private LocalDate startDate;

    //Конструктор
    RecurringTask(String title, String description, LocalDate creationDate, String repeatInterval, LocalDate startDate) {
        super(title, description, creationDate);
        this.repeatInterval = repeatInterval;
        this.startDate = startDate;
    }

    //Геттеры
    public String getRepeatInterval() {
        return repeatInterval;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    //Сеттеры
    public void setRepeatInterval(String repeatInterval) {
        this.repeatInterval = repeatInterval;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nИнтервал повторения: " + repeatInterval +
                "\nДата начала: " + startDate;
    }
}