package com.neftverification_service.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "ifsc_details")
public class Ifsc_Master {

    @Id
    private String ifscCode;
    private String bankName;
    private String branchName;
    private String status;
}

