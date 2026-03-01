package msky.architecture.demo.java.domain;

import msky.architecture.demo.java.domain.impl.SampleRepository;
import msky.architecture.demo.shared.domain.events.EventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("javademoModuleFacadeConfiguration")
public class ModuleFacadeConfiguration {

    @Bean
    ModuleFacade javademoModuleFacade(EventPublisher eventPublisher, SampleRepository sampleRepository) {
        return new ModuleFacade(eventPublisher, sampleRepository);
    }
}
