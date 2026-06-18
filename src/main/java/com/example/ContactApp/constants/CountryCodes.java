package com.example.ContactApp.constants;

import java.util.HashMap;
import java.util.Map;

public class CountryCodes {

    public static final Map<Integer, String> COUNTRY_CODES = new HashMap<>();

    static {
        COUNTRY_CODES.put(91, "India");
        COUNTRY_CODES.put(1, "USA");
        COUNTRY_CODES.put(44, "UK");
        COUNTRY_CODES.put(81, "Japan");
    }

    private CountryCodes() {}
}
