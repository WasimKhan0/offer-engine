package com.example.freeMock.enums;

public enum DocumentCategoryMapper {
    PROOF_OF_BUSINESS_1("PROOF_OF_BUSINESS_1", "PROOF_BUSINESS_1"),
    PROOF_OF_BUSINESS_2("PROOF_OF_BUSINESS_2", "PROOF_BUSINESS_2"),
    PHOTOGRAPH("Photograph", "AUTHORISED_SIGNATORY_SELFIE"),
    PROOF_OF_ADDRESS_1("Proof Of Address 1", "PROOF_OF_ADDRESS_1"),
    PROOF_OF_ADDRESS_2("Proof Of Address 2", "PROOF_OF_ADDRESS_2");


    private final String category;


    private final String businessKey;

    DocumentCategoryMapper(String category, String businessKey) {
        this.category = category;
        this.businessKey = businessKey;
    }


    public String getCategory() {
        return category;
    }

    public String getBusinessKey() {
        return businessKey;
    }
//
//
//    public static String mapCategory(String category, String type) {
//
//        if ((category.equalsIgnoreCase("Other 1")
//                || category.equalsIgnoreCase("Other 2")
//                || category.equalsIgnoreCase("Other 3")
//                || category.equalsIgnoreCase("Other 4"))
//                && type.equalsIgnoreCase("Shop Pic")) {
//            return "SHOP_PICS";
//        }
//
//// Normal enum-based lookup
//        for (DocumentCategoryMapper e : DocumentCategoryMapper.values()) {
//            if (e.category.equalsIgnoreCase(category)) {
//                return e.businessKey;
//            }
//        }
//        return null;
//    }


public static String mapCategory(String category, String type) {

    if ((category.equalsIgnoreCase("Other 1")
            || category.equalsIgnoreCase("Other 2")
            || category.equalsIgnoreCase("Other 3")
            || category.equalsIgnoreCase("Other 4"))
            && type.equalsIgnoreCase("Shop Pic")) {
        return "SHOP_PICS";
    }
    if (category.equalsIgnoreCase("Company Proofs")
            || category.equalsIgnoreCase("PROOF_OF_BUSINESS")) {
        return "GST";
    }


    if (category.equalsIgnoreCase("PROOF_OF_ADDRESS")) {
        return "BO_ADDRESS";
    }

    for (DocumentCategoryMapper e : DocumentCategoryMapper.values()) {
        if (e.category.equalsIgnoreCase(category)) {
            return e.businessKey;
        }
    }
    return null;
}
}

