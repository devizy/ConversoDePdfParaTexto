package com.ConversorPdfETexto.Conversor.Service;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.jspecify.annotations.NonNull;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class PdfService {

    public byte[] converterPdfParaTexto(MultipartFile arquivo) {
        validarPdf(arquivo);

        try (PDDocument document = Loader.loadPDF(arquivo.getBytes())) {

            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);

            byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
            return bytes;
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao tentar gerar arquivo");
        }
    }
    
    
    private void validarPdf(MultipartFile arquivo) {
        if (arquivo == null || arquivo.isEmpty()) {
            throw new RuntimeException("Arquivo vazio!");
        }

        if (arquivo.getContentType() == null ||
                !arquivo.getContentType().equals("application/pdf")) {
            throw new RuntimeException("Apenas PDF permitido!");
        }
    }
}
