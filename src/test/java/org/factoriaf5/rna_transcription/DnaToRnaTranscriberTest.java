package org.factoriaf5.rna_transcription;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DnaToRnaTranscriberTest {

    private final DnaToRnaTranscriber transcriber = new DnaToRnaTranscriber();

    @Test
    void testValidNucleotides() {
        assertEquals('C', transcriber.transcribe('G'));
        assertEquals('G', transcriber.transcribe('C'));
        assertEquals('A', transcriber.transcribe('T'));
        assertEquals('U', transcriber.transcribe('A'));
    }

    @Test
    void testInvalidNucleotide() {
        assertThrows(IllegalArgumentException.class, () -> transcriber.transcribe('X'));
    }
}
