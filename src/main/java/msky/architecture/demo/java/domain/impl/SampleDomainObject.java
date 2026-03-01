package msky.architecture.demo.java.domain.impl;

public final class SampleDomainObject {

    private final String payload;

    private SampleDomainObject(String payload) {
        this.payload = payload;
    }

    public static SampleDomainObject from(String payload) {
        return new SampleDomainObject(payload);
    }

    public String payload() {
        return payload;
    }
}
