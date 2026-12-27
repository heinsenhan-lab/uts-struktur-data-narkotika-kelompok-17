
package repository;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PdfReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void testReadPdf() throws IOException {

        // Membuat PDF sementara untuk pengujian
        Path pdfFile = tempDir.resolve("test-putusan.pdf");

        try (PDDocument document = new PDDocument()) {

            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream content =
                         new PDPageContentStream(document, page)) {

                content.beginText();
                content.setFont(
                        new PDType1Font(Standard14Fonts.FontName.HELVETICA),
                        12
                );

                content.newLineAtOffset(50, 700);

                content.showText("PUTUSAN PENGADILAN NARKOTIKA");
                content.newLineAtOffset(0, -20);

                content.showText("M E N G A D I L I :");
                content.newLineAtOffset(0, -20);

                content.showText("Terdakwa dijatuhi hukuman 3 tahun.");
                content.newLineAtOffset(0, -20);

                content.showText("Denda sebesar Rp1.000.000.000.");
                content.newLineAtOffset(0, -20);

                content.showText("Demikianlah diputuskan");

                content.endText();
            }

            document.save(pdfFile.toFile());
        }

        // Membaca PDF menggunakan PdfReader
        PdfReader reader = new PdfReader();

        String text = reader.readPdf(pdfFile.toString());

        assertNotNull(text);
        assertFalse(text.isBlank());

        assertTrue(text.contains("PUTUSAN PENGADILAN NARKOTIKA"));

        // Menguji ekstraksi bagian vonis
        String vonis = reader.extractSection(
                text,
                "M E N G A D I L I :",
                "Demikianlah diputuskan"
        );

        assertNotNull(vonis);
        assertFalse(vonis.isBlank());
        assertTrue(vonis.contains("3 tahun"));
        assertTrue(vonis.contains("Rp1.000.000.000"));

        System.out.println("PDF berhasil dibaca.");
        System.out.println("Jumlah karakter: " + text.length());
        System.out.println("Hasil ekstraksi vonis:");
        System.out.println(vonis);
    }

    @Test
    void testExtractSectionWithoutEndKeyword() {

        PdfReader reader = new PdfReader();

        String text = "Awal putusan. Bagian vonis. Akhir putusan.";

        String result = reader.extractSection(
                text,
                "Bagian vonis",
                "Kata yang tidak ditemukan"
        );

        assertEquals(
                "Bagian vonis. Akhir putusan.",
                result
        );
    }

    @Test
    void testExtractSectionWithoutStartKeyword() {

        PdfReader reader = new PdfReader();

        String text = "Isi dokumen putusan.";

        String result = reader.extractSection(
                text,
                "Kata tidak ditemukan",
                "Akhir"
        );

        assertEquals("", result);
    }
}
