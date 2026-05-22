package fr.fms.Boardle;

import fr.fms.Boardle.dao.TagRepository;
import fr.fms.Boardle.dao.TaskRepository;
import fr.fms.Boardle.entities.Tag;
import fr.fms.Boardle.entities.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class BoardleApplicationTests {
	@Autowired
	TaskRepository taskRepository;

	@Autowired
	TagRepository tagRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testAddArticle() {
		Tag other = tagRepository.save(new Tag("Other"));
		taskRepository.save(new Task("Test", "", LocalDate.now(), other));

		Task task = taskRepository.findByTitleContains("Test").get(1);

		assertEquals("Test", task.getTitle());
	}
}
