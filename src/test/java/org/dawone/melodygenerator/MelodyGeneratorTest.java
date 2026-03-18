package org.dawone.melodygenerator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;


class MelodyGeneratorTest {

    private MelodyGenerator generator;
    private Set<String> validNotes = Set.of("do", "re", "mi", "fa", "sol", "la", "si");

    @BeforeEach
    void setUp() {
        generator = new MelodyGenerator(new Random());
    }

    @Test
    void generateMelody_MeasuresEquals3_EndsWithDoublePipe() {
        //Arrange
        String melody = generator.generateMelody(3);

        /*
        String[] partes = melody.trim().split(" ");
        String firstNote = partes[0];
        String secondNote = partes[partes.length - 2];
         */

        //Assert
        assertTrue(melody.endsWith("||"));
        //assertEquals(firstNote, secondNote, "La primera y última nota deben coincidir");

    }



    @Test
    @DisplayName("Las notas generadas deben ser válidas (do, re, mi, fa, sol, la ,si")
    void generateMelody_AleatoryMelodyStructure() {
        String melody = generator.generateMelody(7);
        String cleanMelody = melody.replace("|", "");
        String[] notes = cleanMelody.split(" ");
        for (String note : notes) {
            if (!note.isEmpty()) {
                assertTrue(validNotes.contains(note), "La nota" +note+ "no es una nota válida del sistema");
            }
        }
    }

    @Test
    void generateMelody_With1Measure_FirstAndLastNoteShouldMatch() {
        String melody = generator.generateMelody(3);
        String[] notes = melody.split(" ");
        String firstNote = notes[0];

        int positionFinalNote = notes.length - 2;

        String finalNote = notes[positionFinalNote];
        assertEquals(firstNote, finalNote, "La nota de inicio y fin no coinciden");

    }



    @Test
    void generateMelody_With1Measure_verifyMelody4Of28Multiple() {
        String result = generator.generateMelody(1);

        // Quitamos las barras y espacios para que solo queden las notas
        String notes = result.replace("|", "").trim();
        String[] listNotes = notes.split(" ");
        int totalNotas = listNotes.length;


        // Comprobar el tamaño (Mínimo 4, Máximo 28)
        assertTrue(totalNotas >= 4, "La melodía es muy corta");
        assertTrue(totalNotas <= 28, "La melodía es muy larga");


        // Comprobar que es múltiplo de 4
        // Chequeamos si el total es 4, 8, 12, 16, 20, 24 o 28
        boolean esMultiploDeCuatro = (totalNotas == 4 || totalNotas == 8 || totalNotas == 12 ||
                totalNotas == 16 || totalNotas == 20 || totalNotas == 24 ||
                totalNotas == 28);
        assertTrue(esMultiploDeCuatro, "El número de notas no cuadra con compases de 4");

        // Comprobar el final de la canción
        assertTrue(result.endsWith("||"), "Faltan las dos barras del final ||");

    }

}