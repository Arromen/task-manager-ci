package com.example.taskmanager;

import com.example.taskmanager.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TaskIntegrationTest {

    @LocalServerPort int port;

    @Autowired TestRestTemplate rest;

    private String url(String path) { return "http://localhost:"+port+"/api/tasks"+path; }

    @Test
    public void createAndGetTask() {
        Task t = new Task();
        t.setTitle("IT task");
        t.setDescription("desc"); t.setDeadline(LocalDate.now().plusDays(2));
        HttpHeaders headers = new HttpHeaders(); headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Task> e = new HttpEntity<>(t, headers);
        ResponseEntity<Task> resp = rest.postForEntity(url(""), e, Task.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
        Task created = resp.getBody();
        assertNotNull(created);
        assertNotNull(created.getId());

        ResponseEntity<Task> got = rest.getForEntity(url("/"+created.getId()), Task.class);
        assertEquals(HttpStatus.OK, got.getStatusCode());
        assertEquals("IT task", got.getBody().getTitle());
    }
}
