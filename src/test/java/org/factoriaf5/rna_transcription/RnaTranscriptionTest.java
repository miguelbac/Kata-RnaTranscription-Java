package org.factoriaf5.rna_transcription;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RnaTranscriptionTest {

    private final RnaTranscription transcription = new RnaTranscription();

    @Test
    void testFacadeWorksCorrectly() {
        String result = transcription.transcribe("GCTA");
        assertEquals("CGAU", result);
    }
}
