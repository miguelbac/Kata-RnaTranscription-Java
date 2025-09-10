package org.factoriaf5.rna_transcription;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RnaTranscriptionServiceTest {

    private final RnaTranscriptionService service =
            new RnaTranscriptionService(new DnaToRnaTranscriber());

    @Test
    void testFullSequence() {
        String result = service.transcribe("ACGTGGTCTTAA");
        assertEquals("UGCACCAGAAUU", result);
    }

    @Test
    void testEmptySequenceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.transcribe(""));
    }

    @Test
    void testNullSequenceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.transcribe(null));
    }
}
