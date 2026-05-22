package fr.fms.Boardle;

import fr.fms.Boardle.dao.TagRepository;
import fr.fms.Boardle.dao.TaskRepository;
import fr.fms.Boardle.entities.Tag;
import fr.fms.Boardle.entities.Task;
import fr.fms.Boardle.services.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BoardleControllerTests {
    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TagRepository tagRepository;

    @InjectMocks
    private TaskService taskService;

    private Task buildTask() {
        Task task = new Task();
        task.setTitle("Make test");
        task.setDescription("");
        task.setDate(LocalDate.now());
        task.setCompleted(false);
        task.setTag(buildTag());
        task.setId(1L);
        return task;
    }

    private Tag buildTag() {
        return new Tag("Other");
    }

    @Test
    void testfindByCategory() {
        Task task = buildTask();
        Tag tag = buildTag();
        List<Task> tasks = new ArrayList<>();
        tasks.add(task);

        when(tagRepository.findById(tag.getId())).thenReturn(Optional.of(tag));
        when(taskRepository.findByTag(tag)).thenReturn(tasks);

        final List<Task> expected = taskService.findByTag(tag);

        verify(taskRepository).findByTag(tag);
        assertThat(expected).isNotEmpty();
    }

    @Test
    void testCreateTask() {
        Task task = buildTask();
        Tag tag = buildTag();

        when(tagRepository.findById(tag.getId())).thenReturn(Optional.of(tag));
        when(taskRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Task result = taskService.createTask(
                task.getTitle(), task.getDescription(), task.getDate(), task.getTag().getId()
        );

        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    void testDeleteTask() {
        Task task = buildTask();
        Tag tag = buildTag();
        Long taskId = task.getId();

        when(tagRepository.findById(tag.getId())).thenReturn(Optional.of(tag));
        when(taskRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        Task result = taskService.createTask(
                task.getTitle(), task.getDescription(), task.getDate(), task.getTag().getId()
        );

        when(taskRepository.existsById(taskId)).thenReturn(false);
        taskService.deleteTask(taskId);

        verify(taskRepository, times(1)).deleteById(taskId);
    }
}
