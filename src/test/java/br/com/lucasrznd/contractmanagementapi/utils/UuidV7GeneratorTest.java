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

        assertThat(timestamp).isBetween(before, after);
    }

    @Test
    void generate_ShouldBeOrderedByCreationTime() throws InterruptedException {
        UUID first = UuidV7Generator.generate();
        Thread.sleep(2);
        UUID second = UuidV7Generator.generate();

        // PostgreSQL compares uuid as unsigned bytes; the timestamp prefix is always positive, so it matches the string order
        assertThat(first.toString()).isLessThan(second.toString());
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
