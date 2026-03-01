package msky.architecture.demo.java.infra.rest.v1;

import msky.architecture.demo.java.domain.ModuleFacade;
import msky.architecture.demo.java.domain.dto.SampleResponseDto;
import msky.architecture.demo.java.domain.queries.SampleQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/java-showcase")
public class DemoRestController {

    private final ModuleFacade facade;

    public DemoRestController(ModuleFacade facade) {
        this.facade = facade;
    }

    @GetMapping
    public ResponseEntity<SampleResponseDto> show(SampleQuery query) {
        return ResponseEntity.ok(facade.execute(query));
    }
}
