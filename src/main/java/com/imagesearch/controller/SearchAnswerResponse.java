package com.imagesearch.controller;

import com.imagesearch.vector.DocumentResult;

import java.util.List;

public record SearchAnswerResponse(String answer, List<DocumentResult> sources) {
}
