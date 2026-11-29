package com.airtribe.meditrack.interfaces;

public interface Searchable {
    boolean matchesKeyword(String keyword);

    default String getSearchSummary() {
        return "Searchable Medical Record";
    }
}
