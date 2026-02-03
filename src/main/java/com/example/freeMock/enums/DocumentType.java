package com.example.freeMock.enums;

import java.util.Arrays;

public enum DocumentType {
    PAN("PAN"),
    CERTIFICATE_OF_INCORPORATION("COI (Certificate of Incorporation) / Registration Certificate"),
    GST("GST Certificate"),
    MEMORANDUM_OF_ASSOCIATION("MOA (Memorandum of Association)"),
    ARTICLE_OF_ASSOCIATION("AOA (Article of Association)"),
    PARTNERSHIP_DEED("BR/Partnership Deed"),
    UNI_CA_MOA_PARTNERSHIP_DEED("MOA/Rules/ByLaws- (foe societies) / Partnership Deed (for partnership firms)"),
    JURIDICAL_PERSON_MOA("MOA/Rules/ByLaws- (for societies)"),
    BO_DECLARATION("BO Declaration"),
    BO_ADDRESS("BO Address"),
    AADHAAR("AADHAAR"),
    BO_IDENTITY_PROOF("BO Identity Proof"),
    PROOF_OF_ADDRESS("Proof of Address of the registered office"),
    PROOF_PRINCIPLE_PLACE("Proof Principal place of its business (If it is different)"),
    CANCELLED_CHEQUE("Bank Letter/Cancelled Cheque"),
    MEA("MEA"),
    AGREEMENT("Agreement"),
    WEBSITE_TERMS_AND_CONDITION("T&C"),
    REFUND_POLICY("Refund Policy"),
    CUSTOMER_GRIEVANCE_POLICY("Customer Grievance Policy"),
    AUTHORISED_SIGNATORY_ADDRESS("Address of authorised signatory/partner"),
    PROOF_BUSINESS_1("Proof of business 1"),
    PROOF_BUSINESS_2("Proof of business 2"),
    REGISTRATION_CERTIFICATE("Registration Certificate"),
    AUTHORISED_PAN("Authorised pan"),
    LISTS_OF_PEOPLE("List of all Partners/Directory/Trustees/Members"),
    TRUST_DEED("Trust deed"),
    RBI_LICENSE("RBI license (corporative bank)"),
    CHANNELS("Customer Care Channels"),
    LOB_VERIFICATION("Line of Business verification"),
    OWNERSHIP_CHECK("Ownership Check on Website/App"),
    RESTRICTED_STATES("Restricted states (gaming merchant)"),
    TRACK_RECORD_1_YEAR("Track record 1 year existence - MCA registration"),
    UNDERTAKING_MERCHANT_2("Undertaking from merchant (gaming merchant)"),
    MAIL_APPROVAL_SCREENSHOT("Deviation Approval of doc's - Screenshot of mail approval incase of insufficient documents"),
    BR("Board Resolution Document"),
    WEB_CRAWLING("Merchant Website URL"),
    AUTHORISED_SIGNATORY_SELFIE("Authorized signatory Selfie"),
    AUTHORISED_SIGNATORY_PAN("Authorized signatory Pan"),
    WEBSITE_REDIRECTION("Website Redirection"),
    COPYRIGHT("Copyright"),
    MCA_REGISTRATION("MCA Registration"),
    ALL_MCA_PRODUCTS("All MCA Products"),
    POWER_OF_ATTORNEY("Power of attorney"),
    NGO_REGISTRATION("NGO Darpan registration"),
    MERCHANT_APPLICATION_FORM("Merchant Application Form"),
    RESOLUTION_OF_THE_MANAGING_BODY("Resolution of the managing body of such association or body of individuals"),
    BANK_PROOF("bank Proof"),
    PRIVACY_POLICY("Privacy Policy"),
    PERMANENT_ACCOUNT_NUMBER("Permanent Account Number of the company"),
    SHOP_PICS("Shop Pics"),
    CAF("caf"),
    DL("DL"),
    PASSPORT("PASSPORT"),
    VOTER_ID("VOTER_ID"),

    SHOP_PICS1("Shop pics 1"),

    SHOP_PICS2("Shop pics 2"),

    SHOP_PICS3("Shop pics 3");



    private String value;

    DocumentType(String value) {
        this.value = value;
    }

    public String value() {
        return this.value;
    }

//    public static DocumentType fromString(String value) {
//        return Arrays.stream(DocumentType.values())
//                .filter(docType -> docType.name().equalsIgnoreCase(value))
//                .findFirst()
//                .orElseThrow(() -> new InvalidDocumentTypeException(SPGPartnerExceptionCode.INVALID_DOCUMENT_TYPE.errCode(), SPGPartnerExceptionCode.INVALID_DOCUMENT_TYPE.errMsg() + value));
//    }
}
