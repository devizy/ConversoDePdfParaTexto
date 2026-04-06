package com.ConversorPdfETexto.Conversor.Service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class PdfService {
    PDFTextStripper pdfStripper = new PDFTextStripper();
    PDDocument document;

    public ResponseEntity<byte[]> ConvertendoPdfEmTexto(MultipartFile arquivo){
        try (PDDocument document = Loader.loadPDF(arquivo.getBytes())) {

            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);

            byte[] bytes = text.getBytes();

            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=arquivo.txt")
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(bytes);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }




    }
}
