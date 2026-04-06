package com.ConversorPdfETexto.Conversor.Controller;

import com.ConversorPdfETexto.Conversor.Service.PdfService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/upload")
public class PdfController {
    PdfService pdfService;
    public PdfController(PdfService pdfService) {
        this.pdfService = pdfService;
    }
    @PostMapping
    public ResponseEntity<byte[]> receberArquivo(@RequestParam("arquivo") MultipartFile arquivo){
        return pdfService.ConvertendoPdfEmTexto(arquivo);
    }


}
