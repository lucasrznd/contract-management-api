package br.com.lucasrznd.contractmanagementapi.utils;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.BeforeExecutionGenerator;
import org.hibernate.generator.EventType;
import org.hibernate.generator.EventTypeSets;

import java.security.SecureRandom;
import java.util.EnumSet;
import java.util.UUID;

/**
 * Generates time-ordered UUIDs (version 7, RFC 9562): 48 bits of Unix epoch milliseconds, a 12-bit counter and
 * 62 random bits. Ids created later sort after earlier ones, which keeps B-tree indexes compact and
 * "ORDER BY id" chronological.
 * <p>
 * Ids created in the same millisecond stay ordered through the counter (RFC 9562, section 6.2, method 1). The
 * counter starts at a random value in the lower half of its range, which leaves at least 2048 ids per
 * millisecond; when it runs out, the timestamp moves to the next millisecond. If the clock goes back, the last
 * timestamp is kept, so the order is never broken within this JVM.
 * <p>
 * Hibernate 6.6 (Spring Boot 3.5) only ships random (v4) and v1-like time UUIDs, hence this generator.
 */
public class UuidV7Generator implements BeforeExecutionGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final int MAX_COUNTER = 0x0FFF;

    private static long lastTimestamp = -1;
    private static int counter;

    public static synchronized UUID generate() {
        long now = System.currentTimeMillis();
        if (now > lastTimestamp) {
            lastTimestamp = now;
            counter = RANDOM.nextInt(MAX_COUNTER / 2 + 1);
        } else if (counter < MAX_COUNTER) {
            counter++;
        } else {
            lastTimestamp++;
            counter = RANDOM.nextInt(MAX_COUNTER / 2 + 1);
        }

        long mostSigBits = (lastTimestamp << 16) | 0x7000L | counter;
        long leastSigBits = (RANDOM.nextLong() & 0x3FFFFFFFFFFFFFFFL) | 0x8000000000000000L;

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
