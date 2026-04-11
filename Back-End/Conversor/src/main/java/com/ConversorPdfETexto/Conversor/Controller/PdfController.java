package com.ConversorPdfETexto.Conversor.Controller;

import com.ConversorPdfETexto.Conversor.Service.PdfService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/pdf")
public class PdfController {
   private final PdfService pdfService;

    public PdfController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @PostMapping
    public ResponseEntity<byte[]> receberArquivo(@RequestParam("arquivo") MultipartFile arquivo){
        byte[] bytes = pdfService.converterPdfParaTexto(arquivo);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=arquivo.txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(bytes);
    }


}
