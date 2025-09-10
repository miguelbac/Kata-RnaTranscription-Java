package org.factoriaf5.rna_transcription;

public class RnaTranscription {
    private final RnaTranscriptionService transcriptionService;

    public RnaTranscription() {
        this.transcriptionService = new RnaTranscriptionService(new DnaToRnaTranscriber());
    }

    public String transcribe(String dnaStrand) {
        return transcriptionService.transcribe(dnaStrand);
    }
}
