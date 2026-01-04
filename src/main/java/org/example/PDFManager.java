package org.example;


import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;

public class PDFManager {

    public static String readPDF(String path) throws Exception {
        PDDocument document = PDDocument.load(new File(path));
        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);
        document.close();
        return text;
    }

    public static int wordCount(String text) {
        return text.trim().split("\\s+").length;
    }

    public static boolean searchText(String text, String keyword) {
        return text.toLowerCase().contains(keyword.toLowerCase());
    }

    public static String replaceText(String text, String oldWord, String newWord) {
        return text.replace(oldWord, newWord);
    }

    // 🔥 THIS WAS OUTSIDE – NOW FIXED
    public static void saveTextAsPDF(String text, String outputPath) throws Exception {
        PDDocument doc = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        doc.addPage(page);

        PDPageContentStream cs = new PDPageContentStream(doc, page);
        cs.setFont(PDType1Font.HELVETICA, 12);
        cs.beginText();
        cs.setLeading(14.5f);
        cs.newLineAtOffset(40, 750);

        for (String line : text.split("\n")) {
            cs.showText(line);
            cs.newLine();
        }

        cs.endText();
        cs.close();

        doc.save(outputPath);
        doc.close();
    }
}
