package com.example.freeMock.dto;

import lombok.*;

//@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MobDocumentRequest {
    private String mid;
    private String bizType;
    private String category;
    private String name;
    private  String type;
    private String s3Link;
    private String docStatus;
    private String panName;
    private String panDob;

    private String amlMatchStatus;
    private String pepMatchStatus;
    private String  maxTurnOverInLacs;
}
