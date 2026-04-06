package br.com.luisfernandohub.desafiotodolist;

import br.com.luisfernandohub.desafiotodolist.entity.Todo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
class DesafioTodoListApplicationTests {
//    @Autowired
//    private WebTestClient webTestClient;

    @Test
    void testCreateTodoSuccess() {
        var todo = new Todo("todo 1", "desc todo 1", false, 1);


    }

    @Test
    void testCreateTodoError() {

    }

}
