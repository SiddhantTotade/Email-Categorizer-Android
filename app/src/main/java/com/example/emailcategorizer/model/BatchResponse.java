package com.example.emailcategorizer.model;

import java.util.List;

public class BatchResponse {
    private List<CategorizedEmail> results;

    public List<CategorizedEmail> getResults() {
        return results;
    }
}
