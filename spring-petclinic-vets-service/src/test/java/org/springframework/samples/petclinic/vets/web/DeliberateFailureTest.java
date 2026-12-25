package org.springframework.samples.petclinic.vets;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.fail;

class DeliberateFailureTest {

    @Test
    void deliberatelyFailForIsolationExperiment() {
        fail("Intentional failure to verify per-service CI/CD isolation");
    }
}