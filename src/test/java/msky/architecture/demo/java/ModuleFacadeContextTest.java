package msky.architecture.demo.java;

import msky.architecture.demo.java.domain.ModuleFacade;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ModuleFacadeContextTest {

    @Autowired
    private ModuleFacade moduleFacade;

    @Test
    void shouldLoadModuleFacadeBean() {
        assertThat(moduleFacade).isNotNull();
    }
}
