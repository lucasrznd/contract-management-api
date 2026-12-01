package br.com.lucasrznd.contractmanagementapi.utils;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;

import java.security.SecureRandom;
import java.util.EnumSet;
import java.util.UUID;

/**
 * Generates time-ordered UUIDs (version 7, RFC 9562): 48 bits of Unix epoch milliseconds followed by random bits.
 * Ids created later sort after earlier ones, which keeps B-tree indexes compact and "ORDER BY id" chronological.
 * <p>
 * Hibernate 6.6 (Spring Boot 3.5) only ships random (v4) and v1-like time UUIDs, hence this generator.
 */
public class UuidV7Generator implements BeforeExecutionGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public static UUID generate() {
        long timestamp = System.currentTimeMillis();
        long randomA = RANDOM.nextLong();
        long randomB = RANDOM.nextLong();

        long mostSigBits = (timestamp << 16) | 0x7000L | (randomA & 0x0FFFL);
        long leastSigBits = (randomB & 0x3FFFFFFFFFFFFFFFL) | 0x8000000000000000L;

        return new UUID(mostSigBits, leastSigBits);
    }

    @Override
    public Object generate(SharedSessionContractImplementor session, Object owner, Object currentValue, EventType eventType) {
        return generate();
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.INSERT_ONLY;
    }

}
