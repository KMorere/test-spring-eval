package fr.fms.Boardle.services;

import fr.fms.Boardle.dao.TagRepository;
import fr.fms.Boardle.dao.TaskRepository;
import fr.fms.Boardle.entities.Tag;
import fr.fms.Boardle.entities.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TagRepository tagRepository;

    @Transactional
    public List<Task> findByTag(Tag tag) {
        if (tagRepository.findById(tag.getId()).isPresent())
            return taskRepository.findByTag(tag);
        else
            return new ArrayList<>();
    }

    @Transactional
    public Task createTask(String title, String description, LocalDate date, Long tagId) {
        Tag tag = tagRepository.findById(tagId).get();

        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setDate(date);
        task.setTag(tag);

        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        if (taskRepository.existsById(id))
            taskRepository.deleteById(id);
    }
}
