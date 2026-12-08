package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает значение приоритета из параметра запроса ?priority=.
 * Неизвестное значение больше не подменяется на NORMAL: выбрасывается
 * InvalidTaskPriorityException, а исходная IllegalArgumentException сохраняется как cause.
 */
@Component
public class TaskPriorityParser {

    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            // Locale.ROOT - чтобы результат не зависел от языка системы (например турецкая i)
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }
    }
}
