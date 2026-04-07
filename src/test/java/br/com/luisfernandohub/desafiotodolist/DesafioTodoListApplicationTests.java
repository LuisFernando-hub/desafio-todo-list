package br.com.luisfernandohub.desafiotodolist;

import br.com.luisfernandohub.desafiotodolist.entity.Todo;
import br.com.luisfernandohub.desafiotodolist.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DesafioTodoListApplicationTests {
    @Autowired
    private WebTestClient webTestClient;
    @Autowired
    private TodoRepository todoRepository;

    @Test
    void testCreateTodoSuccess() {
        var todo = new Todo("todo 1", "desc todo 1", false, 1);
        webTestClient
                .post()
                .uri("/todos")
                .bodyValue(todo)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray()
                .jsonPath("$.length()").isEqualTo(1)
                .jsonPath("$[0].name").isEqualTo(todo.getName())
                .jsonPath("$[0].description").isEqualTo(todo.getDescription())
                .jsonPath("$[0].isClosed").isEqualTo(todo.getIsClosed())
                .jsonPath("$[0].priority").isEqualTo(todo.getPriority());


    }

    @Test
    void testCreateTodoError() {
        var todo = new Todo("", "", false, 0);
        webTestClient
                .post()
                .uri("/todos")
                .bodyValue(todo)
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void testDeleteTodoSuccess() {
        var todo = todoRepository.save(
            new Todo("todo 1", "desc todo 1", false, 1)
        );

        webTestClient
                .delete()
                .uri("/todos/" + todo.getId())
                .exchange()
                .expectStatus().isOk();
    }

    @Test
    void testDeleteTodoError() {
        webTestClient
                .delete()
                .uri("/todos/null")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void testUpdateTodoSuccess() {
        var todo = todoRepository.save(
                new Todo("todo 1", "desc todo 1", false, 1)
        );

        //TODO: Finish update test
        webTestClient
                .put()
                .uri("/todos")
                .exchange();
    }

}
