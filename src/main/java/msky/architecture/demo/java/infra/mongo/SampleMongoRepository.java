package msky.architecture.demo.java.infra.mongo;

import msky.architecture.demo.java.domain.impl.SampleDomainObject;
import msky.architecture.demo.java.domain.impl.SampleRepository;
import org.springframework.stereotype.Repository;

@Repository("javademoSampleMongoRepository")
public class SampleMongoRepository implements SampleRepository {

    @Override
    public SampleDomainObject save(SampleDomainObject importantBusinessEntity) {
        throw new UnsupportedOperationException("Persist importantBusinessEntity using MongoDB driver");
    }
}
