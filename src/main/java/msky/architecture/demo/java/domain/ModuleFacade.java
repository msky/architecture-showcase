package msky.architecture.demo.java.domain;

import msky.architecture.demo.java.domain.commands.SampleCommand;
import msky.architecture.demo.java.domain.dto.SampleResponseDto;
import msky.architecture.demo.java.domain.events.SampleEvent;
import msky.architecture.demo.java.domain.impl.SampleDomainObject;
import msky.architecture.demo.java.domain.impl.SampleRepository;
import msky.architecture.demo.java.domain.queries.SampleQuery;
import msky.architecture.demo.othermodule.domain.events.EventFromOtherModule;
import msky.architecture.demo.shared.domain.events.EventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public class ModuleFacade {

    private final EventPublisher eventBus;
    private final SampleRepository sampleRepository;

    public ModuleFacade(EventPublisher eventBus, SampleRepository sampleRepository) {
        this.eventBus = eventBus;
        this.sampleRepository = sampleRepository;
    }

    public void execute(SampleCommand command) {
        SampleDomainObject saved = sampleRepository.save(SampleDomainObject.from(command.payload()));
        eventBus.publish(new SampleEvent());
    }

    public SampleResponseDto execute(SampleQuery query) {
        return new SampleResponseDto("java-response:" + query.filter());
    }

    @EventListener
    public void handle(EventFromOtherModule event) {
        // TODO build some read model or trigger extra processing when other modules publish events
    }
}
