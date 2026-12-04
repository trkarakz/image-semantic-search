package com.imagesearch.controller;

public record SearchDocumentRequest(String query, int limit, boolean generateAnswer) {}
