package org.factoriaf5.rna_transcription;

public class DnaToRnaTranscriber implements NucleotideTranscriber {

    @Override
    public char transcribe(char dnaNucleotide) {
        return switch (dnaNucleotide) {
            case 'G' -> 'C';
            case 'C' -> 'G';
            case 'T' -> 'A';
            case 'A' -> 'U';
            default -> throw new IllegalArgumentException("Nucleótido inválido: " + dnaNucleotide);
        };
    }
}
