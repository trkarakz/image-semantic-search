package com.imagesearch.controller;

import com.imagesearch.vector.DocumentResult;
import com.imagesearch.vector.VectorStore;
import com.imagesearch.service.AnswerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final VectorStore vectorStore;
    private final AnswerService answerService;

    public DocumentController(VectorStore vectorStore, AnswerService answerService) {
        this.vectorStore = vectorStore;
        this.answerService = answerService;
    }

    @PostMapping("/index")
    public ResponseEntity<String> indexDocument(@RequestBody IndexDocumentRequest request) {
        vectorStore.indexDocument(request.content(), request.metadata());

        return new ResponseEntity<>("Document indexed successfully", HttpStatus.OK);
    }

    @PostMapping("/search")
    public ResponseEntity<?> searchDocuments(@RequestBody SearchDocumentRequest request) {
        List<DocumentResult> results = vectorStore.similaritySearch(request.query(), request.limit());
        if (!request.generateAnswer()) {
            return ResponseEntity.ok(results);
        }

        String answer = answerService.generateAnswer(request.query(), results);
        return ResponseEntity.ok(new SearchAnswerResponse(answer, results));
    }
}
