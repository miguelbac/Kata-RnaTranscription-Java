package org.factoriaf5.rna_transcription;

public final class App {
    private App() {
    }

    /**
     * Punto de entrada de la aplicación.
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        RnaTranscription transcription = new RnaTranscription();

        String dna = "ACGTGGTCTTAA";
        String rna = transcription.transcribe(dna);

        System.out.println("DNA: " + dna);
        System.out.println("RNA: " + rna);
    }
}
