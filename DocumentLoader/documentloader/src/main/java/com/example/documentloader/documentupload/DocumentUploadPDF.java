package com.example.documentloader.documentupload;

import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dev.langchain4j.data.document.Document;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import static dev.langchain4j.data.document.loader.FileSystemDocumentLoader.loadDocument;

public class DocumentUploadPDF {
    private static final Logger log = LoggerFactory.getLogger(DocumentUploadPDF.class);

    private static Path toPath(String fileName) {
        try {
            URL fileUrl = DocumentUploadPDF.class.getResource(fileName);
            assert fileUrl != null : "Resource not found: " + fileName;
            return Paths.get(fileUrl.toURI());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public static void loadSingleDocument() {
        Path documentPath = toPath("/apple_fruit_detailed.pdf");
        log.info("Loading single document: {}", documentPath);
        Document document = loadDocument(documentPath, new ApacheTikaDocumentParser());
        log.info("Document loaded: {}", document.metadata());
    }

    public static void printDocumentData(){
        Document document = FileSystemDocumentLoader.loadDocument(
                Paths.get("src/main/resources/apple_fruit_detailed.pdf"),
                new ApacheTikaDocumentParser()
        );

        System.out.println("Document loaded: " + document.metadata());
        System.out.println("---Content---");
        System.out.println(document.text()); // add this line
    }

    public static void main(String[] args) {
        //loadSingleDocument();
        printDocumentData();
    }
}