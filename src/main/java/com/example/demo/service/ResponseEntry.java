package com.example.demo.service;

import java.util.List;

public record ResponseEntry(List<String> keywords, List<String> subKeywords, String response) {
}