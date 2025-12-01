package com.skyscanner;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Search {
    // string city
    @JsonProperty
    private String city;

    public Search() {
    }

    public Search(String city) {
        this.city = city;
    }

    public String getCity() {
        return this.city;
    }


}
