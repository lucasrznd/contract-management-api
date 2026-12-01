package br.com.lucasrznd.contractmanagementapi.utils;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class UuidV7GeneratorTest {

    @Test
    void generate_ShouldReturnVersion7WithRfcVariant() {
        UUID uuid = UuidV7Generator.generate();

        assertThat(uuid.version()).isEqualTo(7);
        assertThat(uuid.variant()).isEqualTo(2);
    }

    @Test
    void generate_ShouldEmbedCurrentTimestamp() {
        long before = System.currentTimeMillis();
        UUID uuid = UuidV7Generator.generate();
        long after = System.currentTimeMillis();

        long timestamp = uuid.getMostSignificantBits() >>> 16;

        // After a burst that ran the counter out (see the test below), the timestamp may run a few ms ahead of the clock
        assertThat(timestamp).isBetween(before, after + 1_000);
    }

    @Test
    void generate_ShouldBeOrderedByCreationTime() throws InterruptedException {
        UUID first = UuidV7Generator.generate();
        Thread.sleep(2);
        UUID second = UuidV7Generator.generate();

        // PostgreSQL compares uuid as unsigned bytes, which matches the order of the lowercase hex strings
        assertThat(first.toString()).isLessThan(second.toString());
    }

    @Test
    void generate_InTheSameMillisecond_ShouldStayOrdered() {
        // Thousands of ids per millisecond, which also runs the counter out and moves the timestamp forward
        UUID previous = UuidV7Generator.generate();
        for (int i = 0; i < 100_000; i++) {
            UUID next = UuidV7Generator.generate();
            assertThat(next.toString()).isGreaterThan(previous.toString());
            previous = next;
        }
    }

    @Test
    void generate_ShouldNotRepeat() {
        var generated = new HashSet<UUID>();
        for (int i = 0; i < 10_000; i++) {
            generated.add(UuidV7Generator.generate());
        }

        assertThat(generated).hasSize(10_000);
    }

}
