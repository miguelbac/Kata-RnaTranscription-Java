package org.factoriaf5.rna_transcription;

public class RnaTranscriptionService {
    private final NucleotideTranscriber transcriber;

    public RnaTranscriptionService(NucleotideTranscriber transcriber) {
        this.transcriber = transcriber;
    }

    public String transcribe(String dnaSequence) {
        if (dnaSequence == null || dnaSequence.isBlank()) {
            throw new IllegalArgumentException("La secuencia de DNA no puede estar vacía ni nula.");
        }

        StringBuilder rna = new StringBuilder();

        for (char nucleotide : dnaSequence.toCharArray()) {
            rna.append(transcriber.transcribe(nucleotide));
        }

        return rna.toString();
    }
}
