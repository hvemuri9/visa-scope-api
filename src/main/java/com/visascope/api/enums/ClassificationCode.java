package com.visascope.api.enums;

public enum ClassificationCode {

    AGRICULTURE("11", "Agriculture, Forestry, Fishing and Hunting"),
    MINING("21", "Mining, Quarrying, and Oil and Gas Extraction"),
    UTILITIES("22", "Utilities"),
    CONSTRUCTION("23", "Construction"),
    MANUFACTURING_FOOD("31", "Manufacturing - Food, Beverage & Textile"),
    MANUFACTURING_WOOD("32", "Manufacturing - Wood, Paper & Chemical"),
    MANUFACTURING_METAL("33", "Manufacturing - Metal, Machinery & Electronics"),
    WHOLESALE_TRADE("42", "Wholesale Trade"),
    RETAIL_TRADE("45", "Retail Trade"),
    TRANSPORTATION("48", "Transportation and Warehousing"),
    INFORMATION_TECH("51", "Information Technology"),
    FINANCE("52", "Finance and Insurance"),
    REAL_ESTATE("53", "Real Estate and Rental"),
    PROFESSIONAL_SERVICES("54", "Professional, Scientific and Technical Services"),
    MANAGEMENT("55", "Management of Companies and Enterprises"),
    ADMIN_SUPPORT("56", "Administrative and Support Services"),
    EDUCATION("61", "Educational Services"),
    HEALTHCARE("62", "Health Care and Social Assistance"),
    ARTS("71", "Arts, Entertainment and Recreation"),
    ACCOMMODATION("72", "Accommodation and Food Services"),
    OTHER_SERVICES("81", "Other Services"),
    PUBLIC_ADMIN("92", "Public Administration"),
    UNKNOWN("00", "Unknown / Not Classified");

    private final String code;
    private final String description;

    ClassificationCode(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ClassificationCode fromCode(String code) {
        if (code == null || code.isBlank()) return UNKNOWN;

        String trimmed = code.trim();
        for (ClassificationCode nc : values()) {
            if (nc.getCode().equals(trimmed)) return nc;
        }

        return UNKNOWN;
    }

}
