package com.example.ContactApp.constants;

import java.util.Map;

public class CountryCodeUtil {

    public static String getCountryCode(Object input) {

        if (input instanceof Integer code) {

            String country = CountryCodes.COUNTRY_CODES.get(code);

            if (country != null) {
                return code + "-" + country;
            }
        }

        if (input instanceof String countryName) {

            for (Map.Entry<Integer, String> entry :
                    CountryCodes.COUNTRY_CODES.entrySet()) {

                if (entry.getValue()
                        .equalsIgnoreCase(countryName)) {

                    return entry.getKey() + "-"
                            + entry.getValue();
                }
            }
        }

        return "Invalid Country";
    }

    private CountryCodeUtil() {}
}
